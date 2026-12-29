package com.ami.assistant.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Snooze
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.ami.assistant.AmiApp
import com.ami.assistant.data.Delivery
import com.ami.assistant.ui.theme.AmiTheme
import com.ami.assistant.ui.theme.Coral
import com.ami.assistant.ui.theme.Teal
import com.ami.assistant.ui.theme.TealDark
import com.ami.assistant.voice.TtsManager
import kotlinx.coroutines.launch

class AlertActivity : ComponentActivity() {

    private var tts: TtsManager? = null
    private var mediaPlayer: android.media.MediaPlayer? = null
    private var memoFile: java.io.File? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val id = intent.getLongExtra(EXTRA_ID, -1L)
        val message = intent.getStringExtra(EXTRA_MESSAGE) ?: "Rappel"
        val lang = intent.getStringExtra(EXTRA_LANG) ?: "fr"
        val mode = intent.getStringExtra(EXTRA_MODE) ?: Delivery.SPOKEN
        val speak = intent.getBooleanExtra(EXTRA_SPEAK, mode != Delivery.NOTIFICATION)
        val services = AmiApp.of(application as AmiApp)
        val isCall = mode == Delivery.CALL

        tts = TtsManager(this)
        val repeatCount = services.settings.spokenRepeat
        fun speakRepeated() {
            for (i in 0 until repeatCount) {
                tts?.speak(message, lang, services.settings.speechRate, queueAdd = i > 0)
            }
        }
        fun playMemo() {
            val f = memoFile ?: return
            runCatching {
                mediaPlayer?.release()
                mediaPlayer = android.media.MediaPlayer().apply {
                    setDataSource(f.absolutePath)
                    prepare()
                    start()
                }
            }
        }
        if (speak) {
            lifecycleScope.launch {
                val reminder = runCatching { services.repository.byId(id) }.getOrNull()
                val path = reminder?.audioPath
                val file = path?.let { java.io.File(it) }?.takeIf { it.exists() && it.length() > 0 }
                memoFile = file
                if (file != null) {
                    if (services.settings.memoIntro) {
                        val intro = when (lang) {
                            "en" -> "Here is your voice memo:"
                            "ar" -> "إليك رسالتك الصوتية:"
                            else -> "Voici votre mémo vocal :"
                        }
                        tts?.speak(intro, lang, services.settings.speechRate)
                        kotlinx.coroutines.delay(1300)
                    }
                    playMemo()
                } else {
                    speakRepeated()
                }
            }
        }

        fun finishWith(action: suspend () -> Unit) {
            lifecycleScope.launch {
                runCatching {
                    val r = services.repository.byId(id) ?: return@launch
                    action()
                    @Suppress("UNUSED_EXPRESSION") r
                }
            }
            tts?.stop()
            finish()
        }

        setContent {
            AmiTheme(themeMode = services.settings.themeMode, dynamicColor = services.settings.dynamicColor) {
                AlertScreen(
                    message = message,
                    isCall = isCall,
                    onDone = { finishWith { services.repository.byId(id)?.let { services.repository.done(it) } } },
                    onSnooze = { finishWith { services.repository.byId(id)?.let { services.repository.snooze(it, services.settings.snoozeMinutes) } } },
                    onRepeat = {
                        if (memoFile != null) playMemo() else speakRepeated()
                    },
                    onDecline = { finishWith { services.repository.byId(id)?.let { services.repository.dismiss(it) } } }
                )
            }
        }
    }

    override fun onDestroy() {
        runCatching { mediaPlayer?.release() }
        mediaPlayer = null
        tts?.release(); tts = null
        super.onDestroy()
    }

    companion object {
        const val EXTRA_ID = "id"
        const val EXTRA_MESSAGE = "msg"
        const val EXTRA_LANG = "lang"
        const val EXTRA_MODE = "mode"
        const val EXTRA_SPEAK = "speak"
    }
}

@Composable
private fun AlertScreen(
    message: String,
    isCall: Boolean,
    onDone: () -> Unit,
    onSnooze: () -> Unit,
    onRepeat: () -> Unit,
    onDecline: () -> Unit
) {
    val gradient = Brush.verticalGradient(listOf(Teal, TealDark))
    Box(Modifier.fillMaxSize().background(gradient)) {
        Column(
            Modifier.fillMaxSize().padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                Modifier.size(96.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.22f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    if (isCall) Icons.Filled.Call else Icons.Filled.Refresh,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(44.dp)
                )
            }
            Spacer(Modifier.height(24.dp))
            Text(
                if (isCall) "Ami vous appelle" else "C'est l'heure",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(10.dp))
            Text(
                message,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.92f),
                textAlign = TextAlign.Center
            )
            if (isCall) {
                Spacer(Modifier.height(8.dp))
                Text(
                    "Ceci est un rappel Ami, pas un vrai appel.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center
                )
            }
            Spacer(Modifier.height(36.dp))

            if (isCall) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    CallButton(Coral, Icons.Filled.CallEnd, "Refuser", onDecline)
                    CallButton(Teal, Icons.Filled.Check, "Terminer", onDone)
                }
                Spacer(Modifier.height(14.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    CallButton(Color.White.copy(alpha = 0.25f), Icons.Filled.Refresh, "Répéter", onRepeat)
                    CallButton(Color.White.copy(alpha = 0.25f), Icons.Filled.Snooze, "Snooze", onSnooze)
                }
            } else {
                Button(onClick = onDone, modifier = Modifier.fillMaxWidth().height(56.dp), shape = RoundedCornerShape(18.dp)) {
                    Icon(Icons.Filled.Check, contentDescription = null)
                    Spacer(Modifier.size(8.dp))
                    Text("Terminé", style = MaterialTheme.typography.labelLarge)
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = onSnooze, modifier = Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(16.dp)) {
                        Icon(Icons.Filled.Snooze, contentDescription = null)
                        Spacer(Modifier.size(6.dp)); Text("Snooze")
                    }
                    Button(onClick = onRepeat, modifier = Modifier.weight(1f).height(52.dp), shape = RoundedCornerShape(16.dp)) {
                        Icon(Icons.Filled.Refresh, contentDescription = null)
                        Spacer(Modifier.size(6.dp)); Text("Répéter")
                    }
                }
            }
        }
    }
    DisposableEffect(Unit) { onDispose { } }
}

@Composable
private fun CallButton(color: Color, icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.size(68.dp).clip(CircleShape).background(color)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
        }
        Spacer(Modifier.height(6.dp))
        Text(label, color = Color.White, style = MaterialTheme.typography.labelMedium)
    }
}
