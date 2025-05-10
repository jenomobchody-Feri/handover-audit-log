package com.example.rental.audit

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("handover-audit-log", "engine ready=$ok ($message)") }
    }
}
