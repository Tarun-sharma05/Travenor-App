package com.travenor.admin.di

import com.travenor.admin.data.remote.FirebaseManager
import com.travenor.admin.data.repository.AdminBookingRepositoryImpl
import com.travenor.admin.data.repository.AdminDestinationRepositoryImpl
import com.travenor.admin.domain.repository.AdminBookingRepository
import com.travenor.admin.domain.repository.AdminDestinationRepository
import com.travenor.admin.presentation.screens.AddDestinationViewModel
import com.travenor.admin.presentation.screens.BookingRequestsViewModel
import com.travenor.admin.presentation.screens.DashboardViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val adminModule = module {
    single { FirebaseManager }
    
    single<AdminDestinationRepository> { AdminDestinationRepositoryImpl(get()) }
    single<AdminBookingRepository> { AdminBookingRepositoryImpl(get()) }
    
    viewModel { DashboardViewModel(get()) }
    viewModel { AddDestinationViewModel(get()) }
    viewModel { BookingRequestsViewModel(get()) }
}
