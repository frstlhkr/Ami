# Ami release rules — keep Room entities & reflective entry points
-keep class com.ami.assistant.data.** { *; }
-keep class * extends androidx.room.RoomDatabase { *; }
-dontwarn org.libsodium.**
