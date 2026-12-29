package com.ami.assistant

import android.app.Application
import com.ami.assistant.data.AmiDatabase
import com.ami.assistant.data.AmiSettings
import com.ami.assistant.system.AmiServices

class AmiApp : Application() {
    lateinit var services: AmiServices
        private set

    override fun onCreate() {
        super.onCreate()
        val db = AmiDatabase.get(this)
        val settings = AmiSettings(this)
        services = AmiServices(applicationContext, db, settings)
        com.ami.assistant.system.NotificationHelper.ensureChannels(this)
    }

    companion object {
        fun of(app: Application): AmiServices = (app as AmiApp).services
    }
}
