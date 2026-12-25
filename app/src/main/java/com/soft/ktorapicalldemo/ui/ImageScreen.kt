package com.soft.ktorapicalldemo.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.soft.ktorapicalldemo.R
import com.soft.ktorapicalldemo.model.DummyImage
import com.soft.ktorapicalldemo.ui.theme.AppTheme
import com.soft.ktorapicalldemo.viewmodel.ImageUiState
import com.soft.ktorapicalldemo.viewmodel.ImageViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImageScreen(viewModel: ImageViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // false = first page (list of cards), true = second page (grid)
    var showGrid by rememberSaveable { mutableStateOf(false) }

    // Kept here so each page remembers its scroll position when you switch
    val listState = rememberLazyListState()
    val gridState = rememberLazyGridState()

    // The system back button returns from the grid to the list
    BackHandler(enabled = showGrid) { showGrid = false }

    Scaffold(
        containerColor = AppTheme.colors.background,
        contentColor = AppTheme.colors.textPrimary,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (showGrid) "All images" else "Dummy images",
                        style = AppTheme.typography.screenTitle
                    )
                },
                navigationIcon = {
                    if (showGrid) {
                        IconButton(onClick = { showGrid = false }) {
                            Icon(painterResource(R.drawable.ic_back), contentDescription = "Back")
                        }
                    }
                },
                actions = {
                    if (!showGrid) {
                        IconButton(onClick = { showGrid = true }) {
                            Icon(painterResource(R.drawable.ic_grid), contentDescription = "Show grid")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppTheme.colors.background,
                    titleContentColor = AppTheme.colors.textPrimary,
                    navigationIconContentColor = AppTheme.colors.textPrimary,
                    actionIconContentColor = AppTheme.colors.primary
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when (val state = uiState) {
                ImageUiState.Loading -> CircularProgressIndicator(color = AppTheme.colors.primary)
                is ImageUiState.Success ->
                    if (showGrid) {
                        ImageGrid(state.images, gridState)
                    } else {
                        ImageList(state.images, listState)
                    }
                is ImageUiState.Error -> ErrorMessage(state.message, viewModel::loadImages)
            }
        }
    }
}

@Composable
private fun ImageList(images: List<DummyImage>, state: LazyListState) {
    LazyColumn(
        state = state,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        items(images) { image ->
            ImageCard(image)
        }
    }
}

@Composable
private fun ErrorMessage(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(message, style = AppTheme.typography.body, textAlign = TextAlign.Center)
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(
                containerColor = AppTheme.colors.primary,
                contentColor = AppTheme.colors.onPrimary
            )
        ) {
            Text("Retry", style = AppTheme.typography.label)
        }
    }
}

