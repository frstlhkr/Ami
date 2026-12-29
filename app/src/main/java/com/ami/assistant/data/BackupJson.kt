package com.ami.assistant.data

import org.json.JSONArray
import org.json.JSONObject
import java.time.ZoneId

/**
 * Backup export/import in the same JSON shape as Ami 1.x
 * ({"app":"Ami","format":1,...}) so files stay interchangeable.
 * Uses org.json (built into Android) — no extra dependency.
 */
object BackupJson {

    fun export(reminders: List<ReminderEntity>, exportedAt: Long = System.currentTimeMillis()): String {
        val arr = JSONArray()
        for (r in reminders) {
            val o = JSONObject()
            o.put("text", r.text)
            o.put("triggerAt", r.triggerAt)
            o.put("localDate", r.localDate)
            o.put("localTime", r.localTime)
            o.put("zoneId", r.zoneId)
            if (r.recurrenceType != Recurrence.NONE) o.put("recurrenceType", r.recurrenceType)
            if (r.recurrenceInterval != 1) o.put("recurrenceInterval", r.recurrenceInterval)
            if (r.daysOfWeekMask != 0) o.put("daysOfWeekMask", r.daysOfWeekMask)
            if (r.dayOfMonth != 0) o.put("dayOfMonth", r.dayOfMonth)
            if (r.deliveryMode != Delivery.NOTIFICATION) o.put("deliveryMode", r.deliveryMode)
            if (r.status != Status.ACTIVE) o.put("status", r.status)
            if (r.language != "en") o.put("language", r.language)
            if (!r.audioPath.isNullOrBlank()) o.put("audioPath", r.audioPath)
            o.put("createdAt", r.createdAt)
            arr.put(o)
        }
        val root = JSONObject()
        root.put("app", "Ami")
        root.put("format", 1)
        root.put("exportedAt", exportedAt)
        root.put("reminders", arr)
        return root.toString(2)
    }

    /** Parses a backup file; throws IllegalArgumentException when invalid. New ids are assigned. */
    fun import(jsonText: String): List<ReminderEntity> {
        val root = try { JSONObject(jsonText) } catch (e: Exception) {
            throw IllegalArgumentException("Not a valid Ami backup file", e)
        }
        if (root.optString("app") != "Ami") throw IllegalArgumentException("Not an Ami backup file")
        val arr = root.optJSONArray("reminders") ?: JSONArray()
        val now = System.currentTimeMillis()
        val out = mutableListOf<ReminderEntity>()
        for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val text = o.optString("text").trim()
            if (text.isEmpty()) continue
            val triggerAt = o.optLong("triggerAt", 0L)
            val zone = o.optString("zoneId", ZoneId.systemDefault().id)
            if (triggerAt <= 0L) continue
            val zdt = java.time.Instant.ofEpochMilli(triggerAt).atZone(runCatching { ZoneId.of(zone) }.getOrDefault(ZoneId.systemDefault()))
            out.add(
                ReminderEntity(
                    id = 0,
                    text = text,
                    triggerAt = triggerAt,
                    localDate = o.optString("localDate", zdt.toLocalDate().toString()),
                    localTime = o.optString("localTime", zdt.toLocalTime().toString().substring(0, 5)),
                    zoneId = zone,
                    recurrenceType = Recurrence.normalize(o.optString("recurrenceType", Recurrence.NONE)),
                    recurrenceInterval = o.optInt("recurrenceInterval", 1).coerceAtLeast(1),
                    daysOfWeekMask = o.optInt("daysOfWeekMask", 0),
                    dayOfMonth = o.optInt("dayOfMonth", 0),
                    deliveryMode = Delivery.normalize(o.optString("deliveryMode", Delivery.NOTIFICATION)),
                    status = o.optString("status", Status.ACTIVE)
                        .takeIf { it in setOf(Status.ACTIVE, Status.FIRED, Status.DONE, Status.CANCELLED, Status.MISSED) }
                        ?: Status.ACTIVE,
                    language = o.optString("language", "fr").ifBlank { "fr" },
                    createdAt = o.optLong("createdAt", now).takeIf { it > 0 } ?: now,
                    updatedAt = now,
                    audioPath = o.optString("audioPath", "").ifBlank { null }
                )
            )
        }
        return out
    }
}
