package com.ami.assistant.ui

import android.graphics.Color as AndroidColor
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CallEnd
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Snooze
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import com.ami.assistant.AmiApp
import com.ami.assistant.data.Delivery
import com.ami.assistant.ui.components.BrandMark
import com.ami.assistant.ui.components.UiLang
import com.ami.assistant.ui.components.t
import com.ami.assistant.ui.theme.AmiTheme
import com.ami.assistant.voice.TtsManager
import kotlinx.coroutines.launch

class AlertActivity : ComponentActivity() {

    private var tts: TtsManager? = null
    private var mediaPlayer: android.media.MediaPlayer? = null
    private var memoFile: java.io.File? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
        )
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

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

        var finishing = false
        fun finishWith(action: suspend () -> Unit) {
            if (finishing) return
            finishing = true
            tts?.stop()
            runCatching { mediaPlayer?.stop() }
            lifecycleScope.launch {
                runCatching { action() }
                finish()
            }
        }

        UiLang.code = lang
        setContent {
            AmiTheme(themeMode = 2, dynamicColor = false, forceLightSystemBars = false) {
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

private val AlertBg = listOf(Color(0xFF1B1259), Color(0xFF3525B0), Color(0xFF5A3FE0))
private val AlertWarm = listOf(Color(0xFFFFB36B), Color(0xFFFF8A63), Color(0xFFF25B7E))
private val AlertViolet = listOf(Color(0xFF8575FF), Color(0xFF5A47E8), Color(0xFF3B2BB8))

@Composable
private fun AlertScreen(
    message: String,
    isCall: Boolean,
    onDone: () -> Unit,
    onSnooze: () -> Unit,
    onRepeat: () -> Unit,
    onDecline: () -> Unit
) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(AlertBg))
            .drawBehind {
                drawCircle(Color(0xFF9A7BFF).copy(alpha = 0.32f), radius = size.width * 0.78f, center = Offset(size.width * 0.08f, size.height * 0.06f))
                drawCircle(Color(0xFFFF8A6B).copy(alpha = 0.24f), radius = size.width * 0.62f, center = Offset(size.width * 1.0f, size.height * 0.95f))
                drawCircle(Color.White.copy(alpha = 0.05f), radius = size.width * 0.42f, center = Offset(size.width * 0.92f, size.height * 0.36f))
            }
    ) {
        Column(
            Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .padding(horizontal = 26.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                BrandMark(
                    size = 30.dp,
                    gradient = listOf(Color.White.copy(alpha = 0.24f), Color.White.copy(alpha = 0.10f))
                )
                Spacer(Modifier.width(8.dp))
                Text("Ami", style = MaterialTheme.typography.titleMedium, color = Color.White)
            }

            Spacer(Modifier.weight(0.7f))

            AlertPulse(isCall = isCall, gradient = if (isCall) AlertWarm else AlertViolet)

            Spacer(Modifier.height(26.dp))
            Text(
                if (isCall) t("AMI VOUS APPELLE") else t("C'EST L'HEURE"),
                style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 2.sp),
                color = Color.White.copy(alpha = 0.78f),
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(10.dp))
            Text(
                message,
                style = MaterialTheme.typography.displaySmall,
                color = Color.White,
                textAlign = TextAlign.Center,
                maxLines = 5,
                overflow = TextOverflow.Ellipsis
            )
            if (isCall) {
                Spacer(Modifier.height(12.dp))
                Text(
                    t("Ceci est un rappel Ami, pas un vrai appel."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.68f),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(Modifier.weight(1f))

            if (isCall) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    CallButton(Color(0xFFE5484D), Icons.Rounded.CallEnd, t("Refuser"), onDecline)
                    CallButton(Color(0xFF1FB58F), Icons.Rounded.Check, t("Terminer"), onDone)
                }
                Spacer(Modifier.height(18.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    CallButton(Color.White.copy(alpha = 0.18f), Icons.Rounded.Refresh, t("Répéter"), onRepeat)
                    CallButton(Color.White.copy(alpha = 0.18f), Icons.Rounded.Snooze, t("Snooze"), onSnooze)
                }
            } else {
                Button(
                    onClick = onDone,
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    shape = RoundedCornerShape(22.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color(0xFF2E2390)
                    )
                ) {
                    Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(21.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(t("Terminé"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AlertSecondaryButton(
                        text = t("Snooze"),
                        icon = Icons.Rounded.Snooze,
                        modifier = Modifier.weight(1f),
                        onClick = onSnooze
                    )
                    AlertSecondaryButton(
                        text = t("Répéter"),
                        icon = Icons.Rounded.Refresh,
                        modifier = Modifier.weight(1f),
                        onClick = onRepeat
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun AlertPulse(isCall: Boolean, gradient: List<Color>) {
    val transition = rememberInfiniteTransition(label = "alertPulse")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing)),
        label = "ringProgress"
    )
    val pulse by transition.animateFloat(
        initialValue = 1f,
        targetValue = 1.06f,
        animationSpec = infiniteRepeatable(tween(700), RepeatMode.Reverse),
        label = "orbPulse"
    )
    Box(Modifier.size(200.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.fillMaxSize()) {
            val base = size.minDimension / 2f
            for (offset in listOf(0f, 0.5f)) {
                val p = (progress + offset) % 1f
                drawCircle(
                    color = Color.White.copy(alpha = (1f - p) * 0.30f),
                    radius = base * (0.48f + 0.52f * p),
                    style = Stroke(width = 3.dp.toPx())
                )
            }
            drawCircle(color = Color.White.copy(alpha = 0.08f), radius = base * 0.72f)
        }
        Box(
            Modifier
                .size(104.dp)
                .scale(pulse)
                .clip(CircleShape)
                .background(Brush.linearGradient(gradient)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                if (isCall) Icons.Rounded.Call else Icons.Rounded.NotificationsActive,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(46.dp)
            )
        }
    }
}

@Composable
private fun AlertSecondaryButton(
    text: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.15f),
        contentColor = Color.White,
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
        modifier = modifier
    ) {
        Row(
            Modifier.padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(19.dp))
            Spacer(Modifier.width(8.dp))
            Text(text, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun CallButton(color: Color, icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = color,
            contentColor = Color.White,
            modifier = Modifier.size(72.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = label, modifier = Modifier.size(30.dp))
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(label, color = Color.White, style = MaterialTheme.typography.labelMedium)
    }
}
