package com.eathemeat.transkit.main.data

/**
 * author: PeterX
 * time: 2026/12/18 18:40
 */
class TransmitTask {

    enum class TransmitType {
        WIFI,
        BLUEWTOOTH,
        Infrared,
        MobileData, //蜂窝网络
    }

    var transmitType: TransmitType = TransmitType.WIFI

    var filePath: String = ""

    var progress: Long = 0

    var speed: Long = 0


}