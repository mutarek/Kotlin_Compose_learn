package com.example.first_kmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform