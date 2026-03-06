package com.openclassrooms.notes

import com.openclassrooms.notes.model.Note
import com.openclassrooms.notes.repository.NotesRepository
import kotlinx.coroutines.flow.first
import org.junit.Test
import kotlinx.coroutines.test.runTest

class NotesRepositoryUnitTest {

    @Test
    fun testAddAndGetNotes() = runTest {
        val repository = NotesRepository()

        // Add a new note
        repository.addNote(Note(title = "Test", body = "Hey! it's my second test"))

        // Get the notes
        val notes = repository.notes.first()

        // Content should be correct
        assert(notes[1].title == "Test")
        assert(notes[1].body == "Hey! it's my second test")
    }
}