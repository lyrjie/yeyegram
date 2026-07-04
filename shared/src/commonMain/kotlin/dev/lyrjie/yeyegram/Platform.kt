package dev.lyrjie.yeyegram

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform