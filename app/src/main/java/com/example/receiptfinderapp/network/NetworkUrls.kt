package com.example.receiptfinderapp.network

enum class NetworkUrls(val value: String) {
    PRODUCTION("https://meal-db-sandy.vercel.app")
}

enum class HeaderKeys(val headerName: String, val value: String) {
    X_DB_NAME(headerName = "X-DB-NAME", "bf962b37-f551-48ae-a342-0b6c77603d2f")
}