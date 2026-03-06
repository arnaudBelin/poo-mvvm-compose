package com.openclassrooms.notes

import com.openclassrooms.notes.model.Note
import com.openclassrooms.notes.service.LocalNotesApiService
import org.junit.Assert.assertEquals
import org.junit.Test

class LocalNotesApiServiceUnitTest {
    @Test
    fun testAddAndGetNotes() {
        val apiService = LocalNotesApiService()

        // Clear the notes
        apiService.clearNotes()

        // Size should be 0
        var notes = apiService.getAllNotes()
        assertEquals(0, notes.size)

        // Add a new one
        apiService.addNote(Note(title = "Test", body = "Hey! it's my first test"))

        // Size should be 1
        notes = apiService.getAllNotes()
        assertEquals(1, notes.size)

        // Content should be correct
        assertEquals("Test", notes[0].title)
        assertEquals("Hey! it's my first test", notes[0].body)
    }
}