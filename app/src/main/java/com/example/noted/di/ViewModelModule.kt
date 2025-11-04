package com.example.noted.di

import androidx.room.Room
import com.example.noted.feature_note.data.data_rource.NoteDatabase
import com.example.noted.feature_note.data.repository.NoteRepositoryImpl
import com.example.noted.feature_note.domain.repository.NoteRepository
import com.example.noted.feature_note.domain.use_case.AddNote
import com.example.noted.feature_note.domain.use_case.DeleteNote
import com.example.noted.feature_note.domain.use_case.GetNote
import com.example.noted.feature_note.domain.use_case.GetNotesUseCase
import com.example.noted.feature_note.domain.use_case.NoteUseCases
import com.example.noted.feature_note.presentaion.add_edit_note.AddEditNoteViewModel
import com.example.noted.feature_note.presentaion.notes.NotesViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val ViewModelModule = module {
    // Database
    single {
        Room.databaseBuilder(
            androidContext(),
            NoteDatabase::class.java,
            "notes_db"
        ).build()
    }

    // DAO
    single { get<NoteDatabase>().noteDao() }

    // Repository
    single<NoteRepository> { NoteRepositoryImpl(get()) }

    // Use cases
    factoryOf(::GetNotesUseCase)
    factoryOf(::DeleteNote)
    factoryOf(::AddNote)
    factoryOf(::GetNote)
    single { NoteUseCases(getNotes = get(), deleteNote = get(), addNote = get(), getNote = get()) }

    // ViewModels
    viewModelOf(::NotesViewModel)
    viewModelOf(::AddEditNoteViewModel)
}