package com.enoch02.aptinaija.domain.model

/** Observable state of the bundled question pack import. */
sealed interface PackImportState {
    data object Idle : PackImportState

    data class Importing(
        val progress: Float,
    ) : PackImportState

    data object Ready : PackImportState

    data class Failed(
        val message: String,
    ) : PackImportState
}
