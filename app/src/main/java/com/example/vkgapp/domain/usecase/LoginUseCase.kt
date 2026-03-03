package com.example.vkgapp.domain.usecase

import com.example.vkgapp.domain.repository.UserFirestoreRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.mindrot.jbcrypt.BCrypt

class LoginUseCase(private val userFirestoreRepository: UserFirestoreRepository) {
    suspend operator fun invoke(email: String, passwordIngresada: String): Boolean {
        val user = userFirestoreRepository.getUserByEmail(email)

        return if (user != null) {
            try {
                withContext(Dispatchers.IO) {
                    BCrypt.checkpw(passwordIngresada, user.password)
                }
            } catch (e: IllegalArgumentException) {
                e.printStackTrace()
                false
            }
        } else {
            false
        }
    }
}