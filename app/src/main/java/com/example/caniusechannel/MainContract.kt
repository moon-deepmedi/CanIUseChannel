package com.example.caniusechannel

data class MainUiState(
    val count: Int = 1,
    val navigateToDetail: Boolean = false,
)

sealed interface MainEvent {
    data object OnSnackBarDisplayButtonClick : MainEvent
    data object OnToastDisplayButtonClick : MainEvent
    data object OnNavigateToDetailClick : MainEvent
}

sealed interface MainEffect {
    data class ShowSnackBar(val content: String) : MainEffect
    data class ShowToast(val content: String) : MainEffect
    data object NavigateToDetail : MainEffect
}
