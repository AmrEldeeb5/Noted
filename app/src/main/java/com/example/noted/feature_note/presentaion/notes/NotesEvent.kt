package com.example.noted.feature_note.presentaion.notes

import com.example.noted.feature_note.domain.model.Note
import com.example.noted.feature_note.domain.util.NoteOrder

sealed class NotesEvent{
    data class Order(val noteOrder: NoteOrder): NotesEvent()
    data class deleteNote(val note: Note): NotesEvent()
    object restoreNote: NotesEvent()
    object toggleOrderSection: NotesEvent()
}
