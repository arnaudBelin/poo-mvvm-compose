package com.openclassrooms.notes.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.openclassrooms.notes.model.Note
import com.openclassrooms.notes.repository.NotesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class NoteViewModel: ViewModel() {

  private val notesRepository = NotesRepository()

  private val _noteState = MutableStateFlow<List<Note>>(emptyList())
  val noteState: StateFlow<List<Note>> = _noteState

  fun fetchNotes() {
     viewModelScope.launch(Dispatchers.IO) {
       notesRepository.notes.collect { notes ->
         _noteState.value = notes
       }
     }
  }

  init {
    fetchNotes()
  }
}