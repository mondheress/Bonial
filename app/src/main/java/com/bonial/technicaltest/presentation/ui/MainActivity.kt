package com.bonial.technicaltest.presentation.ui

import com.bonial.technicaltest.presentation.ui.main.ShelfViewModel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.bonial.technicaltest.presentation.ui.main.ShelfScreen
import com.bonial.technicaltest.presentation.ui.theme.BrochureTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: ShelfViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BrochureTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    ShelfScreen(viewModel)
                }
            }
        }
    }
}