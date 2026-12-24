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

    var progress: Float = 0f

    var speed: Long = 0


    fun speedStr() :String{
        return "speed:$speed"
    }

    fun progressStr() : String{
        return "${progress*100}%"
    }

}