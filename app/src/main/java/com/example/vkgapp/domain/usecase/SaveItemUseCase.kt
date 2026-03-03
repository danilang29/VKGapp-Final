package com.example.vkgapp.domain.usecase

import com.example.vkgapp.domain.model.Item
import com.example.vkgapp.domain.repository.ItemFirestoreRepository

class SaveItemUseCase (private val itemFirestoreRepository: ItemFirestoreRepository) {
    suspend operator fun invoke(item: Item): Boolean {
        return itemFirestoreRepository.save(item)
    }
}