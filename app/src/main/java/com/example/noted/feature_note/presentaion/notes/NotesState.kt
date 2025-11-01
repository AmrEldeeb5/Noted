package com.example.noted.feature_note.presentaion.notes

import com.example.noted.feature_note.domain.model.Note
import com.example.noted.feature_note.domain.util.NoteOrder
import com.example.noted.feature_note.domain.util.OrderType

data class NotesState(
    val notes: List<Note> = emptyList(),
    val noteOrder: NoteOrder = NoteOrder.Date(OrderType.Descending),
    val isOrderSectionVisible: Boolean = false
)