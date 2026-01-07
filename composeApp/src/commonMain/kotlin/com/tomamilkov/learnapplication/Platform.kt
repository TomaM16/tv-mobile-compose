package com.tomamilkov.learnapplication

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform