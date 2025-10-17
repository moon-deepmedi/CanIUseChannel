package com.example.caniusechannel

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MainRoute(
    modifier: Modifier = Modifier,
    onNavigateToDetail: () -> Unit,
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val lifecycle = LocalLifecycleOwner.current
    val context = LocalContext.current

    LaunchedEffect(viewModel) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.effects.collect { effect ->
                when (effect) {
                    is MainEffect.ShowSnackBar -> {
                        Log.d("MainRoute", "Effect Collect: $effect")
                        snackbarHostState.showSnackbar(
                            message = effect.content,
                            duration = SnackbarDuration.Short,
                        )

                    }

                    MainEffect.NavigateToDetail -> {
                        Log.d("MainRoute", "Effect Collect: $effect")
                        onNavigateToDetail()
                    }

                    is MainEffect.ShowToast -> {
                        Log.d("MainRoute", "Effect Collect: $effect")
                        Toast.makeText(context, effect.content, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        MainScreen(
            uiState = uiState,
            onEvent = viewModel::onEvent,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
        )
    }
}

@Composable
private fun MainScreen(
    uiState: MainUiState,
    onEvent: (MainEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "다음 표시될 번호 ${uiState.count}",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp),
        )

        Text(
            text = "아래 버튼을 누르면 3초 딜레이 이후 이펙트 발생!",
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Button(
            onClick = {
                Log.d("MainRoute", "스낵바 표시 Event를 ViewModel로 전달")
                onEvent(MainEvent.OnSnackBarDisplayButtonClick)
            },
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text("SnackBar 표시")
        }

        Button(
            onClick = {
                Log.d("MainRoute", "토스트 표시 Event를 ViewModel로 전달")
                onEvent(MainEvent.OnToastDisplayButtonClick)
            },
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text("Toast 표시")
        }

        Button(
            onClick = {
                Log.d("MainRoute", "디테일 페이지 이동 Event를 ViewModel로 전달")
                onEvent(MainEvent.OnNavigateToDetailClick)
            }
        ) {
            Text("Detail Screen으로 이동")
        }
    }
}
