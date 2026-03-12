package com.travenor.customer.di

import com.travenor.customer.data.remote.FirebaseManager
import com.travenor.customer.data.repository.AuthRepositoryImpl
import com.travenor.customer.data.repository.BookingRepositoryImpl
import com.travenor.customer.data.repository.DestinationRepositoryImpl
import com.travenor.customer.domain.repository.AuthRepository
import com.travenor.customer.domain.repository.BookingRepository
import com.travenor.customer.domain.repository.DestinationRepository
import com.travenor.customer.domain.repository.NotificationRepository
import com.travenor.customer.presentation.viewmodels.AuthViewModel
import com.travenor.customer.presentation.viewmodels.BookingsViewModel
import com.travenor.customer.presentation.viewmodels.DetailsViewModel
import com.travenor.customer.presentation.viewmodels.HomeViewModel
import com.travenor.customer.presentation.viewmodels.NotificationViewModel
import com.travenor.customer.presentation.viewmodels.ProfileViewModel
import com.travenor.customer.presentation.viewmodels.SearchViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { FirebaseManager }
    
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    single<DestinationRepository> { DestinationRepositoryImpl(get()) }
    single<BookingRepository> { BookingRepositoryImpl(get()) }
    single<NotificationRepository> { com.travenor.customer.data.repository.NotificationRepositoryImpl(get()) }
    single { com.travenor.customer.data.repository.DataSeeder(get()) }
    
    viewModel { AuthViewModel(get()) }
    viewModel { HomeViewModel(get()) }
    viewModel { SearchViewModel(get()) }
    viewModel { BookingsViewModel(get(), get()) }
    viewModel { DetailsViewModel(get(), get(), get()) }
    viewModel { ProfileViewModel(get(), get()) }
    viewModel { NotificationViewModel(get()) }
}
