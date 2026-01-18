package ru.nsu.ydushkin.usnewsapp.domain.usecase

import ru.nsu.ydushkin.usnewsapp.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke (email: String, password: String): Result<Unit> {
        return repository.login(email, password)
    }
}
