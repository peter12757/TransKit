package com.eathemeat.transkit.main

import android.app.Activity
import androidx.compose.runtime.currentCompositionLocalContext
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import com.eathemeat.transkit.main.data.TransmitTask
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * author:PeterX
 * time:2024/4/14 0014
 */
class MainViewModel: ViewModel() {

    val _playItems = MutableStateFlow(mutableListOf<TransmitTask>())
    val playItems: StateFlow<MutableList<TransmitTask>> = _playItems.asStateFlow()


    init {
    }




}

