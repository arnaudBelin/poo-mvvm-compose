package com.openclassrooms.notes.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.openclassrooms.notes.model.Note
import com.openclassrooms.notes.repository.NotesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteViewModel @Inject constructor(
  private val notesRepository: NotesRepository
): ViewModel() {

  private val _noteState = MutableStateFlow<List<Note>>(emptyList())
  val noteState: StateFlow<List<Note>> = _noteState

  fun fetchNotes() {
     viewModelScope.launch(Dispatchers.IO) {
       notesRepository.notes.collect { notes ->
         _noteState.value = notes
       }
     }
  }

  fun addNote(note: Note) {
      notesRepository.addNote(note)
      fetchNotes()
  }
}