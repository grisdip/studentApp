package mx.edu.bachilleres.studentApp.data.persistent

import android.app.Application
import android.content.Intent
import android.widget.Toast

class Data :Application() {
    companion object {
        lateinit var shared: Shared
    }

    override fun onCreate() {
        super.onCreate()
        shared = Shared(applicationContext)
    }
}