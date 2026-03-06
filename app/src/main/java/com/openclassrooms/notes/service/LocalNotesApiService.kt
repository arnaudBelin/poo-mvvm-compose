package com.openclassrooms.notes.service

import com.openclassrooms.notes.model.Note

/**
 * Implementation of the [NotesApiService] interface that stores note in local
 */
class LocalNotesApiService : NotesApiService {

    val notes = mutableListOf(
        Note("La vie est belle", "La vie est belle, pleine de choses à voir et à faire. Profitez de chaque moment et ne laissez jamais personne vous dire que vous ne pouvez pas faire ce que vous voulez."),
    )

    override fun addNote(note: Note) {
        notes.add(note)
    }

    override fun getAllNotes(): List<Note> {
        return notes.toList()
    }

    override fun clearNotes() {
        notes.clear()
    }
}