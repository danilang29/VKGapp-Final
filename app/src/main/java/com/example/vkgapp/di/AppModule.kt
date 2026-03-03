package com.example.vkgapp.di

import com.example.vkgapp.domain.repository.ItemFirestoreRepository
import com.example.vkgapp.domain.repository.UserFirestoreRepository
import com.example.vkgapp.domain.usecase.CreateUserUseCase
import com.example.vkgapp.domain.usecase.DeleteItemUseCase
import com.example.vkgapp.domain.usecase.GetItemsUseCase
import com.example.vkgapp.domain.usecase.LoginUseCase
import com.example.vkgapp.domain.usecase.SaveItemUseCase
import com.example.vkgapp.presentation.viewmodel.CreateItemViewModel
import com.example.vkgapp.presentation.viewmodel.ItemsViewModel
import com.example.vkgapp.presentation.viewmodel.LoginScreenViewModel
import com.example.vkgapp.presentation.viewmodel.RegisterScreenViewModel
import com.google.firebase.firestore.FirebaseFirestore
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { FirebaseFirestore.getInstance() }
    single { ItemFirestoreRepository(get()) }
    single { UserFirestoreRepository(get()) }
    factory { GetItemsUseCase(get()) }
    factory { DeleteItemUseCase(get()) }
    factory { SaveItemUseCase(get()) }
    factory { CreateUserUseCase(get()) }
    factory { LoginUseCase(get()) }
    viewModel { ItemsViewModel(get(), get()) }
    viewModel { CreateItemViewModel(get()) }
    viewModel { RegisterScreenViewModel(get()) }
    viewModel { LoginScreenViewModel(get()) }
}