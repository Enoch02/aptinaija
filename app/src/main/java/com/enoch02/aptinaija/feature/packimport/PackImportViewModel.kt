package com.enoch02.aptinaija.feature.packimport

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enoch02.aptinaija.domain.model.PackImportState
import com.enoch02.aptinaija.domain.repository.QuestionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PackImportViewModel
    @Inject
    constructor(
        private val questions: QuestionRepository,
    ) : ViewModel() {
        val state: StateFlow<PackImportState> = questions.packImportState

        init {
            retry()
        }

        fun retry() {
            viewModelScope.launch {
                runCatching { questions.ensurePackImported() }
            }
        }
    }
