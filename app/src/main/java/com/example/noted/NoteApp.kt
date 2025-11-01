package com.example.noted

import android.app.Application
import com.example.noted.di.AppModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class NoteApp: Application() {
    override fun onCreate(){
        super.onCreate()



        startKoin {
            androidLogger()
            androidContext(this@NoteApp)
            modules(AppModule)
        }
    }
}