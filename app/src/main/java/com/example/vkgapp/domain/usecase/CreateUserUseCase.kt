package com.example.vkgapp.domain.usecase

import com.example.vkgapp.domain.model.User
import com.example.vkgapp.domain.repository.UserFirestoreRepository

class CreateUserUseCase (private val userFirestoreRepository: UserFirestoreRepository) {
    suspend operator fun invoke(user: User): Result<Boolean> {
        val existingUser = userFirestoreRepository.getUserByEmail(user.email)

        if (existingUser != null) {
            return Result.failure(Exception("El correo ya está registrado"))
        }

        val success = userFirestoreRepository.save(user)
        return if (success) Result.success(true) else Result.failure(Exception("Error al guardar"))
    }
}