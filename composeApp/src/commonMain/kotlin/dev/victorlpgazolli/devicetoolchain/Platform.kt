package dev.victorlpgazolli.devicetoolchain

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform