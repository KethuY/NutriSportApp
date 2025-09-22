package com.kethu.trials

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform