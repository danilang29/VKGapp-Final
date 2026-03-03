package com.example.vkgapp.domain.usecase

import com.example.vkgapp.domain.repository.ItemFirestoreRepository

class DeleteItemUseCase(private val itemFirestoreRepository: ItemFirestoreRepository) {
    suspend operator fun invoke(id: String): Boolean {
        return itemFirestoreRepository.delete(id)
    }
}