package com.example.caniusechannel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val _uiState: MutableStateFlow<MainUiState> = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    private val _effects: Channel<MainEffect> = Channel(Channel.BUFFERED)
    val effects: Flow<MainEffect> = _effects.receiveAsFlow()

    fun onEvent(event: MainEvent) {
        when (event) {
            MainEvent.OnSnackBarDisplayButtonClick -> onSnackbarDisplayClicked()
            MainEvent.OnNavigateToDetailClick -> onNavigateToDetailClicked()
            MainEvent.OnToastDisplayButtonClick -> onToastDisplayClicked()
        }
    }

    private fun onSnackbarDisplayClicked() {
        viewModelScope.launch {
            runCatching {
                delay(3000) // 서버 통신 시간이라 가정
            }.onSuccess {
                _effects.send(MainEffect.ShowSnackBar("${_uiState.value.count}번 스낵바!"))
                _uiState.update { MainUiState(count = it.count + 1) }
            }
        }
    }

    private fun onToastDisplayClicked() {
        viewModelScope.launch {
            runCatching {
                delay(3000) // 서버 통신 시간이라 가정
            }.onSuccess {
                _effects.send(MainEffect.ShowToast("${_uiState.value.count}번 토스트!"))
                _uiState.update { MainUiState(count = it.count + 1) }
            }
        }
    }

    private fun onNavigateToDetailClicked() {
        viewModelScope.launch {
            runCatching {
                delay(3000) // 서버 통신 했다 가정
            }.onSuccess {
                _effects.send(MainEffect.NavigateToDetail)
            }
        }
    }
}
