package com.example.receiptfinderapp.network

import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject


class NetworkInterceptor @Inject constructor() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val originalUrl = originalRequest.url

        val newUrl = originalUrl
            .newBuilder()
            .build()

        val newRequest = originalRequest.newBuilder()
            .url(newUrl)
            .addHeader(HeaderKeys.X_DB_NAME.headerName, HeaderKeys.X_DB_NAME.value)
            .build()

        return chain.proceed(newRequest)
    }
}