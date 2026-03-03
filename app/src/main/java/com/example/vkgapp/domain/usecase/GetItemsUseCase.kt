package com.example.vkgapp.domain.usecase

import com.example.vkgapp.domain.model.Item
import com.example.vkgapp.domain.repository.ItemFirestoreRepository
import kotlinx.coroutines.flow.Flow

class GetItemsUseCase(private val itemFirestoreRepository: ItemFirestoreRepository) {
    operator fun invoke(): Flow<List<Item>> {
        return itemFirestoreRepository.list()
    }
}