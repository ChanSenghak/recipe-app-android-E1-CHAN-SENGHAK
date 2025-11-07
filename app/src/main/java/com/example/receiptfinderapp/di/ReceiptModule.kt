package com.example.receiptfinderapp.di

import com.example.receiptfinderapp.data.datasource.remote.ReceiptAPI
import com.example.receiptfinderapp.data.repository.ReceiptRepository
import com.example.receiptfinderapp.data.repository.ReceiptRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import retrofit2.Retrofit


@Module
@InstallIn(ViewModelComponent::class)
class ReceiptModule {
    @Provides
    fun provideReceiptService(retrofit: Retrofit): ReceiptAPI =
        retrofit.create(ReceiptAPI::class.java)

    @Provides
    fun provideReceiptRepository(
        receiptApi: ReceiptAPI
    ): ReceiptRepository = ReceiptRepositoryImpl(receiptApi)
}
