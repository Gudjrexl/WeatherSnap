package com.example.weathersnap.ViewModel

import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathersnap.Model.DraftReportEntity
import com.example.weathersnap.Repository.ReportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DraftViewModel @Inject constructor(

    private val repository: ReportRepository

) : ViewModel() {

    private val _draft =
        MutableStateFlow<DraftReportEntity?>(null)

    val draft =
        _draft.asStateFlow()

    var notes by mutableStateOf("")
        private set

    var imageUri by mutableStateOf<Uri?>(null)
        private set

    init {

        loadDraft()
    }

    private fun loadDraft() {

        viewModelScope.launch {

            val data =
                repository.getDraft()

            _draft.value = data

            notes =
                data?.notes ?: ""

            imageUri =
                data?.imageUri
                    ?.takeIf {
                        it.isNotEmpty()
                    }
                    ?.let {
                        Uri.parse(it)
                    }
        }
    }

    fun updateNotes(
        value: String
    ) {

        notes = value
    }

    fun updateImage(
        uri: Uri?
    ) {

        imageUri = uri
    }

    fun saveDraft(
        draft: DraftReportEntity
    ) {

        viewModelScope.launch {

            repository.saveDraft(draft)
        }
    }

    fun clearDraft() {

        viewModelScope.launch {

            repository.clearDraft()
        }
    }
}