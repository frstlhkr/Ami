package com.ami.assistant.voice

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import java.io.File
import java.util.UUID

/**
 * Voice-memo capture — same format as 1.x: AAC in MPEG-4 container,
 * mono 44.1 kHz 96 kb/s, files `filesDir/memos/memo-<uuid>.m4a`.
 */
class MemoRecorder(private val context: Context) {

    private var recorder: MediaRecorder? = null
    private var outputFile: File? = null
    private var startMs = 0L

    val isRecording: Boolean get() = recorder != null
    val elapsedMs: Long get() = if (recorder != null) System.currentTimeMillis() - startMs else 0L

    fun start(): Boolean {
        if (recorder != null) return true
        return try {
            val dir = File(context.filesDir, "memos").apply { mkdirs() }
            val file = File(dir, "memo-${UUID.randomUUID()}.m4a")
            @Suppress("DEPRECATION")
            val rec = if (Build.VERSION.SDK_INT >= 31) MediaRecorder(context) else MediaRecorder()
            rec.setAudioSource(MediaRecorder.AudioSource.MIC)
            rec.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            rec.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            rec.setAudioChannels(1)
            rec.setAudioSamplingRate(44100)
            rec.setAudioEncodingBitRate(96000)
            rec.setOutputFile(file.absolutePath)
            rec.prepare()
            rec.start()
            recorder = rec
            outputFile = file
            startMs = System.currentTimeMillis()
            true
        } catch (t: Throwable) {
            releaseQuietly()
            false
        }
    }

    fun currentAmplitude(): Int = try { recorder?.maxAmplitude ?: 0 } catch (_: Throwable) { 0 }

    /** Stops and returns the file path, or null when too short/invalid (file deleted). */
    fun stop(): String? {
        val rec = recorder ?: return null
        val file = outputFile
        recorder = null
        outputFile = null
        return try {
            rec.stop()
            rec.release()
            val path = file?.absolutePath
            if (file == null || !file.exists() || file.length() < 1024L ||
                System.currentTimeMillis() - startMs < 800L
            ) {
                file?.delete()
                null
            } else path
        } catch (t: Throwable) {
            runCatching { rec.release() }
            file?.delete()
            null
        }
    }

    fun cancel() {
        val rec = recorder ?: return
        recorder = null
        try { rec.stop() } catch (_: Throwable) {}
        runCatching { rec.release() }
        outputFile?.delete()
        outputFile = null
    }

    private fun releaseQuietly() {
        runCatching { recorder?.release() }
        recorder = null
        outputFile = null
    }
}
