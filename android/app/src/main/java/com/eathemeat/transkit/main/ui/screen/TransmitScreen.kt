package com.eathemeat.transkit.main.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.eathemeat.transkit.main.MainViewModel
import com.eathemeat.transkit.main.ui.theme.TransApplicationTheme

/**
 * author: PeterX
 * time: 2026/12/16 15:33
 */
@Composable
fun TransmitScreen (modifier: Modifier = Modifier, viewModel: MainViewModel = viewModel()){
}



@Preview(showBackground = true)
@Composable
fun TransmitScreenPreview() {
    TransApplicationTheme {
        TransmitScreen()
    }
}