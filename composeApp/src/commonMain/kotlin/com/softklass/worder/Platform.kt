package com.softklass.worder

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform