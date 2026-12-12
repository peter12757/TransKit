package com.eathemeat.transdroid.main.data

import android.net.Uri

data class FileItem(
    val id: Long = System.currentTimeMillis(),
    val uri: Uri? = null,
    val previewUrl: String,
    val fileName: String,
    val fileSize: Long,
    val mimeType: String
) {
    val isImage: Boolean get() = mimeType.startsWith("image/")
}

data class TransferTask(
    val file: FileItem,
    var progress: Float = 0f,
    var status: TransferStatus = TransferStatus.Pending,
    var speed: Long = 0L // bytes per second
)