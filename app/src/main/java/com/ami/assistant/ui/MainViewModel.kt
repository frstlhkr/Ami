package com.ami.assistant.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.ami.assistant.AmiApp
import com.ami.assistant.data.Delivery
import com.ami.assistant.data.ReminderEntity
import com.ami.assistant.data.Recurrence
import com.ami.assistant.domain.CommandParser
import com.ami.assistant.domain.Draft
import com.ami.assistant.domain.ParseOutcome
import com.ami.assistant.voice.TtsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime
import java.time.ZoneId
import java.time.ZonedDateTime

data class ChatMsg(val text: String, val mine: Boolean, val at: Long = System.currentTimeMillis())

class MainViewModel(app: Application) : AndroidViewModel(app) {

    val services = AmiApp.of(app)
    val settings get() = services.settings

    val activeReminders: StateFlow<List<ReminderEntity>> =
        services.repository.active.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val firedReminders: StateFlow<List<ReminderEntity>> =
        services.repository.fired.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val history =
        services.repository.history.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _messages = MutableStateFlow<List<ChatMsg>>(listOf(greeting()))
    val messages: StateFlow<List<ChatMsg>> = _messages

    private val _listening = MutableStateFlow(false)
    val listening: StateFlow<Boolean> = _listening

    private val _speaking = MutableStateFlow(false)
    val speaking: StateFlow<Boolean> = _speaking

    var pendingDraft: Draft? = null
        private set
    private var awaiting: String? = null // "task" | "time"

    // Settings mirrors for Compose recomposition
    val wakeEnabledState = MutableStateFlow(settings.wakeEnabled)
    val wakePhraseState = MutableStateFlow(settings.wakePhrase)
    val deliveryState = MutableStateFlow(settings.defaultDelivery)
    val snoozeState = MutableStateFlow(settings.snoozeMinutes)
    val languageState = MutableStateFlow(settings.language)
    val themeState = MutableStateFlow(settings.themeMode)
    val dynamicState = MutableStateFlow(settings.dynamicColor)
    val silentState = MutableStateFlow(settings.respectSilent)
    val rateState = MutableStateFlow(settings.speechRate)
    val beepState = MutableStateFlow(settings.activationSound)

    var pendingExportJson: String? = null

    private val tts by lazy { TtsManager(app) }

    init {
        // Re-arm alarms on every launch (1.x behaviour, kept): heals after force-stop/kills.
        viewModelScope.launch { runCatching { services.repository.rearmAll() } }
    }

    fun setListening(v: Boolean) { _listening.value = v }

    private fun fr() = settings.language != "en"

    private fun greeting(): ChatMsg {
        val name = "Ami"
        return if (fr()) ChatMsg("Bonjour, je suis $name. Dites-moi un rappel, par exemple : « rappelle-moi d'appeler maman demain à 18 h ».", mine = false)
        else ChatMsg("Hello, I'm $name. Tell me a reminder, for example: \"remind me to call mum tomorrow at 6 pm\".", mine = false)
    }

    fun say(text: String, speak: Boolean = true) {
        _messages.value = _messages.value + ChatMsg(text, mine = false)
        if (speak) {
            _speaking.value = true
            tts.speak(text, settings.language, settings.speechRate)
        }
    }

    fun handleUserText(raw: String) {
        val text = raw.trim()
        if (text.isBlank()) return
        _messages.value = _messages.value + ChatMsg(text, mine = true)
        viewModelScope.launch { process(text) }
    }

    private suspend fun process(raw: String) {
        val zone = ZoneId.systemDefault()
        val now = ZonedDateTime.now(zone)
        val lang = settings.language

        // Continue a pending question (task/time missing)
        val pending = pendingDraft
        if (pending != null && awaiting != null) {
            when (awaiting) {
                "task" -> {
                    val dt = pending.dateTime
                    if (dt != null) {
                        val draft = pending.copy(task = raw.trim().trim('.', '!'))
                        pendingDraft = null; awaiting = null
                        createFromDraft(draft)
                        return
                    }
                }
                "time" -> {
                    val combined = "${pending.task} $raw"
                    val outcome = CommandParser.parse(combined, lang, now, zone)
                    if (outcome is ParseOutcome.Create) {
                        pendingDraft = null; awaiting = null
                        createFromDraft(outcome.draft)
                        return
                    }
                }
            }
            pendingDraft = null; awaiting = null
        }

        when (val outcome = CommandParser.parse(raw, lang, now, zone)) {
            is ParseOutcome.Create -> createFromDraft(outcome.draft)
            is ParseOutcome.Ask -> {
                pendingDraft = outcome.draft; awaiting = outcome.field
                val q = if (outcome.field == "task") {
                    if (fr()) "Que dois-je vous rappeler ?" else "What should I remind you about?"
                } else {
                    if (fr()) "Pour quand ? Par exemple : « demain à 8 h » ou « dans 10 minutes »."
                    else "When? For example: \"tomorrow at 8 am\" or \"in 10 minutes\"."
                }
                say(q)
            }
            ParseOutcome.ListReminders -> {
                val list = services.repository.allOnce().filter { it.status == "ACTIVE" }
                if (list.isEmpty()) {
                    say(if (fr()) "Vous n'avez aucun rappel à venir." else "You have no upcoming reminders.")
                } else {
                    val lines = list.take(8).joinToString("\n") { r ->
                        val z = InstantZoned(r)
                        "• ${r.text} — ${fmtDateTime(z)}${if (r.isRecurring()) " (${labelRecurrence(r)})" else ""}"
                    }
                    say((if (fr()) "Voici vos rappels :\n" else "Here are your reminders:\n") + lines)
                }
            }
            ParseOutcome.CancelLast -> {
                val cancelled = services.repository.cancelLastActive()
                say(
                    if (cancelled != null) (if (fr()) "J'ai annulé : « ${cancelled.text} »." else "Cancelled: \"${cancelled.text}\".")
                    else if (fr()) "Il n'y a aucun rappel actif à annuler." else "There is no active reminder to cancel."
                )
            }
            ParseOutcome.SnoozeLast -> {
                val fired = services.repository.lastActiveOnce()
                val recent = services.repository.allOnce().lastOrNull { it.status == "FIRED" }
                val target = recent ?: fired
                if (target != null) {
                    services.repository.snooze(target, settings.snoozeMinutes)
                    say(if (fr()) "D'accord, je vous le rappellerai dans ${settings.snoozeMinutes} minutes." else "OK, I'll remind you again in ${settings.snoozeMinutes} minutes.")
                } else say(if (fr()) "Aucun rappel à reporter." else "Nothing to snooze.")
            }
            ParseOutcome.Help -> say(
                if (fr()) "Exemples : « dans 10 minutes, appeler maman », « demain à 8 h, réunion », « tous les jours à 7 h, sport », « liste mes rappels », « annule le dernier rappel »."
                else "Examples: \"in 10 minutes, call mum\", \"tomorrow at 8 am, meeting\", \"every day at 7 am, gym\", \"list my reminders\", \"cancel the last reminder\"."
            )
            is ParseOutcome.Error -> say(outcome.message)
        }
    }

    private suspend fun createFromDraft(draft: Draft) {
        val dt = draft.dateTime ?: return
        val zone = dt.zone
        val entity = ReminderEntity(
            text = draft.task.ifBlank { if (fr()) "Rappel" else "Reminder" },
            triggerAt = dt.toInstant().toEpochMilli(),
            localDate = dt.toLocalDate().toString(),
            localTime = dt.toLocalTime().toString().substring(0, 5),
            zoneId = zone.id,
            recurrenceType = draft.recurrenceType,
            recurrenceInterval = draft.recurrenceInterval,
            daysOfWeekMask = draft.daysOfWeekMask,
            dayOfMonth = draft.dayOfMonth,
            deliveryMode = draft.deliveryMode ?: settings.defaultDelivery,
            language = settings.language
        )
        services.repository.create(entity)
        say(
            if (fr()) "C'est noté : « ${entity.text} » ${fmtDateTime(dt)}${if (entity.isRecurring()) " (${labelRecurrence(entity)})" else ""}."
            else "Done: \"${entity.text}\" at ${fmtDateTime(dt)}${if (entity.isRecurring()) " (${labelRecurrence(entity)})" else ""}."
        )
    }

    /** Quick chip: create a reminder in [minutes] with [label] task. */
    fun quickReminder(minutes: Long, label: String) {
        viewModelScope.launch {
            val dt = ZonedDateTime.now(ZoneId.systemDefault()).plusMinutes(minutes)
            createFromDraft(
                Draft(task = label, dateTime = dt, deliveryMode = settings.defaultDelivery)
            )
        }
    }

    fun tonight() = quickReminder( ((ZonedDateTime.now(ZoneId.systemDefault()).withHour(20).withMinute(0).withSecond(0).withNano(0).toInstant().toEpochMilli() - System.currentTimeMillis()) / 60000).coerceAtLeast(1), if (fr()) "Rappel" else "Reminder")
    fun tomorrowMorning() {
        viewModelScope.launch {
            val dt = ZonedDateTime.now(ZoneId.systemDefault()).plusDays(1).withHour(8).withMinute(0).withSecond(0).withNano(0)
            createFromDraft(Draft(task = if (fr()) "Rappel" else "Reminder", dateTime = dt, deliveryMode = settings.defaultDelivery))
        }
    }

    // ---------- CRUD used by the UI ----------
    fun done(r: ReminderEntity) = viewModelScope.launch { services.repository.done(r) }
    fun snooze(r: ReminderEntity, minutes: Int = settings.snoozeMinutes) = viewModelScope.launch { services.repository.snooze(r, minutes) }
    fun dismiss(r: ReminderEntity) = viewModelScope.launch { services.repository.dismiss(r) }
    fun delete(r: ReminderEntity) = viewModelScope.launch { services.repository.delete(r) }
    fun cancel(r: ReminderEntity) = viewModelScope.launch { services.repository.cancel(r) }

    fun saveEdited(original: ReminderEntity, text: String, date: LocalDate, time: LocalTime, recurrence: String, interval: Int, mask: Int, dayOfMonth: Int, delivery: String) {
        viewModelScope.launch {
            val zone = runCatching { ZoneId.of(original.zoneId) }.getOrDefault(ZoneId.systemDefault())
            val zdt = ZonedDateTime.of(date, time, zone)
            val updated = original.copy(
                text = text.trim(), triggerAt = zdt.toInstant().toEpochMilli(),
                localDate = date.toString(), localTime = time.toString().substring(0, 5),
                recurrenceType = recurrence, recurrenceInterval = interval.coerceAtLeast(1),
                daysOfWeekMask = mask, dayOfMonth = dayOfMonth, deliveryMode = delivery,
                status = "ACTIVE", snoozeUntil = null, updatedAt = System.currentTimeMillis()
            )
            services.repository.update(updated)
            say(if (fr()) "Rappel mis à jour." else "Reminder updated.")
        }
    }

    fun addManual(text: String, date: LocalDate, time: LocalTime, recurrence: String, delivery: String) {
        viewModelScope.launch {
            val zone = ZoneId.systemDefault()
            val zdt = ZonedDateTime.of(date, time, zone)
            val mask = if (recurrence == Recurrence.WEEKLY) (1 shl (date.dayOfWeek.value - 1)) else 0
            services.repository.create(
                ReminderEntity(
                    text = text.trim(), triggerAt = zdt.toInstant().toEpochMilli(),
                    localDate = date.toString(), localTime = time.toString().substring(0, 5),
                    zoneId = zone.id, recurrenceType = recurrence, daysOfWeekMask = mask,
                    dayOfMonth = if (recurrence == Recurrence.MONTHLY) date.dayOfMonth else 0,
                    deliveryMode = delivery, language = settings.language
                )
            )
        }
    }

    // ---------- Settings ----------
    fun setWakeEnabled(v: Boolean) {
        settings.wakeEnabled = v; wakeEnabledState.value = v
        if (v) {
            val ok = com.ami.assistant.voice.WakeWordService.start(getApplication())
            if (!ok) say(if (fr()) "L'écoute n'a pas pu démarrer : vérifiez le micro et les autorisations, puis réessayez depuis les réglages." else "Listening couldn't start: check microphone permissions and try again in Settings.", speak = false)
        } else {
            com.ami.assistant.voice.WakeWordService.stop(getApplication())
        }
    }
    fun setWakePhrase(v: String) { settings.wakePhrase = v; wakePhraseState.value = settings.wakePhrase }
    fun setDelivery(v: String) { settings.defaultDelivery = v; deliveryState.value = v }
    fun setSnooze(v: Int) { settings.snoozeMinutes = v; snoozeState.value = settings.snoozeMinutes }
    fun setLanguage(v: String) { settings.language = v; languageState.value = v }
    fun setTheme(v: Int) { settings.themeMode = v; themeState.value = v }
    fun setDynamic(v: Boolean) { settings.dynamicColor = v; dynamicState.value = v }
    fun setSilent(v: Boolean) { settings.respectSilent = v; silentState.value = v }
    fun setRate(v: Float) { settings.speechRate = v; rateState.value = v }
    fun setBeep(v: Boolean) { settings.activationSound = v; beepState.value = v }

    fun prepareExport() {
        viewModelScope.launch {
            val all = services.repository.allOnce()
            pendingExportJson = com.ami.assistant.data.BackupJson.export(all)
        }
    }

    fun importJson(text: String, onDone: (String) -> Unit) {
        viewModelScope.launch {
            runCatching {
                val items = com.ami.assistant.data.BackupJson.import(text)
                val n = services.repository.importAll(items)
                onDone(if (fr()) "Import terminé : $n rappel(s)." else "Import done: $n reminder(s).")
            }.onFailure {
                onDone(if (fr()) "Import impossible : fichier invalide." else "Import failed: invalid file.")
            }
        }
    }

    fun clearHistory() {
        viewModelScope.launch { services.repository.clearHistory() }
    }

    fun deleteAllData() {
        viewModelScope.launch {
            com.ami.assistant.voice.WakeWordService.stop(getApplication())
            services.repository.deleteAllData()
            settings.clearAll()
            wakeEnabledState.value = false; wakePhraseState.value = settings.wakePhrase
            deliveryState.value = settings.defaultDelivery; snoozeState.value = settings.snoozeMinutes
            languageState.value = settings.language; themeState.value = settings.themeMode
            dynamicState.value = settings.dynamicColor; silentState.value = settings.respectSilent
            rateState.value = settings.speechRate; beepState.value = settings.activationSound
            _messages.value = listOf(greeting())
        }
    }

    fun testVoice() {
        tts.speak(if (fr()) "Bonjour, je suis Ami ! Voici ma voix." else "Hello, I'm Ami! This is my voice.", settings.language, settings.speechRate)
        _speaking.value = true
    }

    fun stopSpeaking() { tts.stop(); _speaking.value = false }

    override fun onCleared() {
        tts.release()
        super.onCleared()
    }

    // ---------- formatting helpers ----------
    fun fmtDateTime(z: ZonedDateTime): String {
        val today = LocalDate.now(z.zone)
        val datePart = when (z.toLocalDate()) {
            today -> if (fr()) "aujourd'hui" else "today"
            today.plusDays(1) -> if (fr()) "demain" else "tomorrow"
            else -> z.toLocalDate().toString()
        }
        return "$datePart à ${z.toLocalTime().toString().substring(0, 5)}"
    }

    fun labelRecurrence(r: ReminderEntity): String = when (r.recurrenceType) {
        Recurrence.DAILY -> if (r.recurrenceInterval > 1) "tous les ${r.recurrenceInterval} jours" else if (fr()) "tous les jours" else "daily"
        Recurrence.WEEKLY -> if (r.recurrenceInterval > 1) "toutes les ${r.recurrenceInterval} semaines" else if (fr()) "chaque semaine" else "weekly"
        Recurrence.MONTHLY -> if (r.recurrenceInterval > 1) "tous les ${r.recurrenceInterval} mois" else if (fr()) "chaque mois" else "monthly"
        Recurrence.YEARLY -> if (fr()) "chaque année" else "yearly"
        else -> ""
    }

    fun InstantZoned(r: ReminderEntity): ZonedDateTime =
        java.time.Instant.ofEpochMilli(r.effectiveAt()).atZone(
            runCatching { ZoneId.of(r.zoneId) }.getOrDefault(ZoneId.systemDefault())
        )
}
