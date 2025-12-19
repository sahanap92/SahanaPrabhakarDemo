package com.example.sahanaprabhakardemo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sahanaprabhakardemo.data.repository.HoldingsRepository
import com.example.sahanaprabhakardemo.domain.HoldingsData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class HoldingsViewModel(
    private val repository: HoldingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<HoldingsUiState>(HoldingsUiState.Loading)
    val uiState: StateFlow<HoldingsUiState> = _uiState

    fun fetchHoldings() {
        viewModelScope.launch {
            _uiState.value = HoldingsUiState.Loading
            try {
                val data = repository.getUserHoldings()
                println("HoldingsViewModel totalInvestment:: ${data.totalInvestment}")
                println("HoldingsViewModel userHoldingsList:: ${data.userHoldings.size}")
                _uiState.value = HoldingsUiState.Success(data)
            } catch (e: Exception) {
                println("HoldingsViewModel Exception:: $e")
                _uiState.value = HoldingsUiState.Error(
                    e.message ?: "Something went wrong"
                )
            }
        }
    }
}

sealed class HoldingsUiState {
    object Loading : HoldingsUiState()
    data class Success(val holdingsData: HoldingsData) : HoldingsUiState()
    data class Error(val message: String) : HoldingsUiState()
}

