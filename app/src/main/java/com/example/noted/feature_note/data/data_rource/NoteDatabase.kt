package com.example.noted.feature_note.data.data_rource

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.noted.feature_note.domain.model.Note

@Database(
    entities = [Note::class],
    version = 1,
    exportSchema = false
)
abstract class NoteDatabase: RoomDatabase() {

    abstract fun noteDao(): NoteDao
}