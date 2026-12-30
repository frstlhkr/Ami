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
import com.ami.assistant.voice.MemoRecorder
import com.ami.assistant.voice.TtsManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.delay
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
    val styleState = MutableStateFlow(settings.templateStyle)
    val customTemplateState = MutableStateFlow(settings.customTemplate)
    val repeatState = MutableStateFlow(settings.spokenRepeat)
    val confirmState = MutableStateFlow(settings.alwaysConfirm)
    val periodsState = MutableStateFlow(settings.useDefaultPeriodTimes)
    val morningState = MutableStateFlow(settings.morningTime)
    val afternoonState = MutableStateFlow(settings.afternoonTime)
    val eveningState = MutableStateFlow(settings.eveningTime)
    val nightState = MutableStateFlow(settings.nightTime)
    val followTzState = MutableStateFlow(settings.followTz)
    val notifSoundState = MutableStateFlow(settings.notificationSound)
    val memoIntroState = MutableStateFlow(settings.memoIntro)
    val memoAutoStopState = MutableStateFlow(settings.memoAutoStop)
    val onboardingState = MutableStateFlow(settings.onboardingDone)

    private val memoRecorder by lazy { MemoRecorder(getApplication()) }
    private val _memoRecording = MutableStateFlow(false)
    val memoRecording: StateFlow<Boolean> = _memoRecording
    private var pendingMemoPath: String? = null

    var pendingExportJson: String? = null

    private val tts by lazy { TtsManager(app).also { engine -> engine.onDone = { _speaking.value = false } } }

    init {
        // Re-arm alarms on every launch (1.x behaviour, kept): heals after force-stop/kills.
        viewModelScope.launch { runCatching { services.repository.rearmAll() } }
    }

    fun setListening(v: Boolean) { _listening.value = v }

    private fun fr() = settings.language == "fr"

    private fun greeting(): ChatMsg {
        val name = "Ami"
        return when (settings.language) {
            "ar" -> ChatMsg("مرحبا، أنا $name. قل لي تذكيرا، مثال: «ذكرني بالاتصال بأمي غدا الساعة 18».", mine = false)
            "fr" -> ChatMsg("Bonjour, je suis $name. Dites-moi un rappel, par exemple : « rappelle-moi d'appeler maman demain à 18 h ».", mine = false)
            else -> ChatMsg("Hello, I'm $name. Tell me a reminder, for example: \"remind me to call mum tomorrow at 6 pm\".", mine = false)
        }
    }

    private fun periodTimes(): Map<String, LocalTime> = mapOf(
        "matin" to parseClock(settings.morningTime, LocalTime.of(8, 0)),
        "apresmidi" to parseClock(settings.afternoonTime, LocalTime.of(14, 0)),
        "soir" to parseClock(settings.eveningTime, LocalTime.of(20, 0)),
        "nuit" to parseClock(settings.nightTime, LocalTime.of(22, 0))
    )

    private fun parseClock(v: String, fallback: LocalTime): LocalTime =
        runCatching { LocalTime.parse(v) }.getOrDefault(fallback)

    fun finishOnboarding() {
        settings.onboardingDone = true
        onboardingState.value = true
    }

    /** Re-open the first-launch tour from Settings -> About. */
    fun replayOnboarding() {
        settings.onboardingDone = false
        onboardingState.value = false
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
                "confirm" -> {
                    val norm = com.ami.assistant.domain.TextNormalizer.normalize(raw)
                    val ok = norm.startsWith("oui") || norm.startsWith("ok") || norm.contains("d accord") || norm.contains("valide") || norm.startsWith("yes") || norm.startsWith("نعم")
                    val no = norm.startsWith("non") || norm.contains("annule") || norm.startsWith("no") || norm.startsWith("لا")
                    if (ok) {
                        pendingDraft = null; awaiting = null
                        createFromDraft(pending)
                        return
                    }
                    if (no) {
                        pendingDraft = null; awaiting = null
                        say(if (fr()) "D'accord, je n'enregistre pas ce rappel." else "OK, I won't save that reminder.")
                        return
                    }
                    say(if (fr()) "Confirmer ce rappel ? Répondez oui ou non." else "Confirm this reminder? Say yes or no.")
                    return
                }
                "memoTime" -> {
                    val norm = com.ami.assistant.domain.TextNormalizer.normalize(raw)
                    if (norm.startsWith("non") || norm.startsWith("annul") || norm.startsWith("no") || norm.startsWith("cancel") || norm.startsWith("لا")) {
                        pendingDraft = null; awaiting = null; pendingMemoPath = null
                        say(if (fr()) "D'accord, le mémo est annulé." else "OK, memo cancelled.")
                        return
                    }
                    val outcome = CommandParser.parse("rappel $raw", lang, now, zone, periodTimes(), settings.useDefaultPeriodTimes)
                    if (outcome is ParseOutcome.Create) {
                        val draft = outcome.draft.copy(
                            task = when (lang) { "ar" -> "رساله صوتيه"; "en" -> "Voice memo"; else -> "Mémo vocal" },
                            audioPath = pendingMemoPath
                        )
                        pendingDraft = null; awaiting = null; pendingMemoPath = null
                        createFromDraft(draft)
                        return
                    }
                    say(if (fr()) "Je n'ai pas compris le moment. Essayez « demain à 8 h » ou « dans 10 minutes »." else "I didn't understand the time. Try \"tomorrow at 8 am\" or \"in 10 minutes\".")
                    return
                }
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
                    val outcome = CommandParser.parse(combined, lang, now, zone, periodTimes(), settings.useDefaultPeriodTimes)
                    if (outcome is ParseOutcome.Create) {
                        pendingDraft = null; awaiting = null
                        createFromDraft(outcome.draft)
                        return
                    }
                }
            }
            pendingDraft = null; awaiting = null
        }

        when (val outcome = CommandParser.parse(raw, lang, now, zone, periodTimes(), settings.useDefaultPeriodTimes)) {
            is ParseOutcome.Create -> {
                if (settings.alwaysConfirm && outcome.draft.audioPath == null) {
                    pendingDraft = outcome.draft; awaiting = "confirm"
                    val dt = outcome.draft.dateTime
                    say(
                        (if (fr()) "Je programme : « ${outcome.draft.task} »" else "I'll set: \"${outcome.draft.task}\"") +
                        (dt?.let { " ${fmtDateTime(it)}" } ?: "") +
                        if (fr()) ". Confirmer ? (oui/non)" else ". Confirm? (yes/no)"
                    )
                } else createFromDraft(outcome.draft)
            }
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
            language = settings.language,
            audioPath = draft.audioPath
        )
        services.repository.create(entity)
        say(
            when (settings.language) {
                "ar" -> "تم: «${entity.text}» ${fmtDateTime(dt)}"
                "fr" -> "C'est noté : « ${entity.text} » ${fmtDateTime(dt)}${if (entity.isRecurring()) " (${labelRecurrence(entity)})" else ""}."
                else -> "Done: \"${entity.text}\" at ${fmtDateTime(dt)}${if (entity.isRecurring()) " (${labelRecurrence(entity)})" else ""}."
            }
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

    fun addManual(
        text: String, date: LocalDate, time: LocalTime, recurrence: String, delivery: String,
        interval: Int = 1, mask: Int = 0, dayOfMonth: Int = 0, audioPath: String? = null
    ) {
        viewModelScope.launch {
            val zone = ZoneId.systemDefault()
            val zdt = ZonedDateTime.of(date, time, zone)
            val finalMask = when {
                mask != 0 -> mask
                recurrence == Recurrence.WEEKLY -> (1 shl (date.dayOfWeek.value - 1))
                else -> 0
            }
            services.repository.create(
                ReminderEntity(
                    text = text.trim(), triggerAt = zdt.toInstant().toEpochMilli(),
                    localDate = date.toString(), localTime = time.toString().substring(0, 5),
                    zoneId = zone.id, recurrenceType = recurrence,
                    recurrenceInterval = interval.coerceAtLeast(1), daysOfWeekMask = finalMask,
                    dayOfMonth = if (recurrence == Recurrence.MONTHLY) (if (dayOfMonth in 1..31) dayOfMonth else date.dayOfMonth) else 0,
                    deliveryMode = delivery, language = settings.language, audioPath = audioPath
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
    fun setSnooze(v: Int) { settings.snoozeMinutes = v.coerceIn(1, 240); snoozeState.value = settings.snoozeMinutes }
    fun setLanguage(v: String) { settings.language = v; languageState.value = v }
    fun setTheme(v: Int) { settings.themeMode = v; themeState.value = v }
    fun setDynamic(v: Boolean) { settings.dynamicColor = v; dynamicState.value = v }
    fun setSilent(v: Boolean) { settings.respectSilent = v; silentState.value = v }
    fun setRate(v: Float) { settings.speechRate = v; rateState.value = v }
    fun setBeep(v: Boolean) { settings.activationSound = v; beepState.value = v }

    // ---------- Voice memo (1.x parity) ----------

    fun toggleMemo() {
        if (_memoRecording.value) stopMemoAndAskTime() else startMemo()
    }

    fun startMemo() {
        if (_memoRecording.value) return
        val ok = memoRecorder.start()
        if (!ok) {
            say(if (fr()) "Impossible d'enregistrer : vérifiez le microphone." else "Recording failed: check the microphone.", speak = false)
            return
        }
        _memoRecording.value = true
        _messages.value = _messages.value + ChatMsg(if (fr()) "Enregistrement du mémo… touchez à nouveau pour arrêter." else "Recording your memo… tap again to stop.", mine = true)
        viewModelScope.launch {
            if (settings.memoAutoStop) {
                var silentMs = 0L
                var lastAmp = 0
                while (_memoRecording.value) {
                    delay(400)
                    if (!_memoRecording.value) break
                    val amp = memoRecorder.currentAmplitude()
                    if (memoRecorder.elapsedMs > 2000 && amp < 500) silentMs += 400 else silentMs = 0
                    lastAmp = amp
                    if (silentMs >= 2000 && memoRecorder.elapsedMs > 3000) {
                        stopMemoAndAskTime()
                        break
                    }
                }
                @Suppress("UNUSED_EXPRESSION") lastAmp
            }
        }
    }

    fun stopMemoAndAskTime() {
        if (!_memoRecording.value) return
        _memoRecording.value = false
        val path = memoRecorder.stop()
        if (path == null) {
            say(if (fr()) "Mémo trop court, je l'ai supprimé. Réessayez en parlant un peu plus longtemps." else "Memo too short, discarded. Try again.", speak = false)
            return
        }
        pendingMemoPath = path
        pendingDraft = Draft(task = when (settings.language) { "ar" -> "رساله صوتيه"; "en" -> "Voice memo"; else -> "Mémo vocal" }, audioPath = path)
        awaiting = "memoTime"
        say(if (fr()) "Mémo enregistré. Pour quand ? Par exemple « demain à 8 h » ou « dans 10 minutes »." else "Memo saved. When should it play? For example \"tomorrow at 8 am\" or \"in 10 minutes\".")
    }

    fun cancelMemo() {
        _memoRecording.value = false
        memoRecorder.cancel()
        pendingMemoPath = null
    }

    // ---------- New settings setters ----------

    fun setStyle(v: String) { settings.templateStyle = v; styleState.value = v }
    fun setCustomTemplate(v: String) { settings.customTemplate = v; customTemplateState.value = v }
    fun setRepeat(v: Int) { settings.spokenRepeat = v.coerceIn(1, 3); repeatState.value = settings.spokenRepeat }
    fun setAlwaysConfirm(v: Boolean) { settings.alwaysConfirm = v; confirmState.value = v }
    fun setUsePeriods(v: Boolean) { settings.useDefaultPeriodTimes = v; periodsState.value = v }
    fun setMorning(v: String) { settings.morningTime = v; morningState.value = v }
    fun setAfternoon(v: String) { settings.afternoonTime = v; afternoonState.value = v }
    fun setEvening(v: String) { settings.eveningTime = v; eveningState.value = v }
    fun setNight(v: String) { settings.nightTime = v; nightState.value = v }
    fun setFollowTz(v: Boolean) { settings.followTz = v; followTzState.value = v }
    fun setNotifSound(v: Boolean) { settings.notificationSound = v; notifSoundState.value = v }
    fun setMemoIntro(v: Boolean) { settings.memoIntro = v; memoIntroState.value = v }
    fun setMemoAutoStop(v: Boolean) { settings.memoAutoStop = v; memoAutoStopState.value = v }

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
            styleState.value = settings.templateStyle; customTemplateState.value = settings.customTemplate
            repeatState.value = settings.spokenRepeat; confirmState.value = settings.alwaysConfirm
            periodsState.value = settings.useDefaultPeriodTimes
            morningState.value = settings.morningTime; afternoonState.value = settings.afternoonTime
            eveningState.value = settings.eveningTime; nightState.value = settings.nightTime
            followTzState.value = settings.followTz; notifSoundState.value = settings.notificationSound
            memoIntroState.value = settings.memoIntro; memoAutoStopState.value = settings.memoAutoStop
            onboardingState.value = settings.onboardingDone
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
