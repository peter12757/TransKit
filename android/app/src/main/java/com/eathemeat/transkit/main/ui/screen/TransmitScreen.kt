package com.eathemeat.transkit.main.ui.screen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.eathemeat.transkit.main.MainViewModel
import com.eathemeat.transkit.main.data.TransmitTask
import com.eathemeat.transkit.main.ui.icon.Add
import com.eathemeat.transkit.main.ui.icon.JIcons
import com.eathemeat.transkit.main.ui.icon.bluetooth
import com.eathemeat.transkit.main.ui.theme.TransApplicationTheme
import com.eathemeat.transkit.main.ui.theme.dashBorder
import com.example.test.more_vert

/**
 * author: PeterX
 * time: 2026/12/16 15:33
 */
@Composable
fun TransmitScreen(modifier: Modifier = Modifier, viewModel: MainViewModel = viewModel()) {
    val TransmitList by viewModel.playItems.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier
            .padding(vertical = 4.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        stickyHeader {
            TransmitItemAdd()
        }
        items(items = TransmitList) {
            TransmitItemScreen(item = it)
        }
    }


}

@Composable
fun TransmitItemScreen(modifier: Modifier = Modifier, item: TransmitTask) {
    val bakColor = when (item.transmitType) {
        TransmitTask.TransmitType.WIFI -> Color.Blue
        else -> Color.Black
    }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.2f)
            .clickable(enabled = true, onClick = {
                Log.d("TransmitScreen", "TransmitScreen: add task")
            })
            .background(
                color = bakColor.copy(alpha = 0.3f), // 半透明白色
                shape = RoundedCornerShape(10.dp)
            )
            .border( // 可选：添加微弱的半透明边框增强质感
                width = 1.dp,
                color = bakColor.copy(alpha = 0.3f),
                shape = RoundedCornerShape(10.dp)
            )
    ) {
        Column(modifier = modifier
            .fillMaxSize()) {
            Spacer(modifier = Modifier.weight(1f))
            Row(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.2f), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
                Spacer(modifier = Modifier.fillMaxWidth(0.03f))
                Icon(imageVector = JIcons.COMMON.bluetooth, contentDescription = "bluetooth",modifier = Modifier.fillMaxHeight())
                Text(text = item.filePath, style = MaterialTheme.typography.titleMedium,modifier = Modifier.fillMaxHeight(), textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.weight(1f))
                Icon(imageVector = JIcons.COMMON.more_vert, contentDescription = "more",modifier = Modifier.fillMaxHeight())
            }
            Spacer(modifier = Modifier.weight(1f))
            Row(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.2f), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Start) {
                Spacer(modifier = Modifier.fillMaxWidth(0.03f))
                LinearProgressIndicator(
                    progress = { item.progress },
                    modifier = Modifier.fillMaxWidth(0.8f).height(10.dp)
                )
                Spacer(modifier = Modifier.fillMaxWidth(0.05f))
                Text(text = item.progressStr(), style = MaterialTheme.typography.titleMedium,modifier = Modifier.fillMaxHeight(), textAlign = TextAlign.Center)
            }

            Spacer(modifier = Modifier.weight(1f))
            Row(modifier = Modifier.fillMaxWidth().fillMaxHeight(0.3f), verticalAlignment = Alignment.CenterVertically) {
                Spacer(modifier = Modifier.fillMaxWidth(0.03f))
                Text(text = item.speedStr(), style = MaterialTheme.typography.titleMedium,modifier = Modifier.fillMaxHeight(), textAlign = TextAlign.Center)
            }
            Spacer(modifier = Modifier.weight(1f))

        }

    }

}

@Composable
fun TransmitItemAdd(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .fillMaxWidth(0.95f)
            .fillMaxHeight(0.2f)
            .clickable(enabled = true, onClick = {
                Log.d("TransmitScreen", "TransmitScreen: add task")
            })
            .background(
                color = Color.White.copy(alpha = 0.3f), // 半透明白色
                shape = RoundedCornerShape(10.dp)
            )
            .border( // 可选：添加微弱的半透明边框增强质感
                width = 1.dp,
                color = Color.White.copy(alpha = 0.3f),
                shape = RoundedCornerShape(10.dp)
            ), contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = JIcons.COMMON.Add,
            contentDescription = "add task", // 无障碍描述，纯装饰性图片可设为 null
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.95f)
                .padding(10.dp)
                .dashBorder(cornerRadiusDp = 20.dp),
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 120)
@Composable
fun TransmitItemScreenPreview() {
    TransApplicationTheme {
        TransmitItemScreen(item = TransmitTask().apply {
            transmitType = TransmitTask.TransmitType.WIFI
            filePath = "/asdajhgsd/sdgd"
            progress=0.65f
            speed = 566
        })
    }
}



@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun TransmitScreenPreview() {
    TransApplicationTheme {
        TransmitScreen()
    }
}