// Marshal Wahl
package com.example.livefishfacts.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.livefishfacts.FishFactsApplication
import com.example.livefishfacts.model.FishFact
import com.example.livefishfacts.model.FishFactsRepository
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface FishFactsUiState {
    data class Success(val facts: List<FishFact>) : FishFactsUiState
    object Error : FishFactsUiState
    object Loading : FishFactsUiState
}

class FishFactsViewModel(
    private val fishFactsRepository: FishFactsRepository
) : ViewModel() {
    var fishFactsUiState: FishFactsUiState by mutableStateOf(FishFactsUiState.Loading)
        private set

    init {
        getFishFacts()
    }

    fun getFishFacts() {
        viewModelScope.launch {
            fishFactsUiState = FishFactsUiState.Loading
            fishFactsUiState = try {
                FishFactsUiState.Success(fishFactsRepository.getFishFacts())
            } catch (e: IOException) {
                FishFactsUiState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as FishFactsApplication)
                val fishFactsRepository = application.container.fishFactsRepository
                FishFactsViewModel(fishFactsRepository = fishFactsRepository)
            }
        }
    }
}