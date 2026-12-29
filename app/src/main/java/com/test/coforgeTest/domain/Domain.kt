package com.test.coforgeTest.domain

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

data class User(val name: String, val username: String, val email: String)
data class BankAccount(val type: String, val maskedNumber: String, val balanceCents: Long)
data class HomeData(val user: User, val accounts: List<BankAccount>)

interface AuthRepository {
    val isLoggedIn: Flow<Boolean>
    suspend fun login(username: String, password: String): Boolean
    suspend fun logout()
}
interface UserRepository { suspend fun getUser(): User }
interface AccountRepository { fun getAccounts(): List<BankAccount> }

sealed interface LoginResult {
    data object Success : LoginResult
    data class Error(val message: String) : LoginResult
}

class LoginUseCase @Inject constructor(private val repo: AuthRepository) {
    suspend operator fun invoke(username: String, password: String): LoginResult = when {
        username.isBlank() -> LoginResult.Error("Username is required")
        password.isBlank() -> LoginResult.Error("Password is required")
        repo.login(username.trim(), password) -> LoginResult.Success
        else -> LoginResult.Error("Invalid username or password")
    }
}

class CheckAuthUseCase @Inject constructor(private val repo: AuthRepository) {
    val isLoggedIn: Flow<Boolean> get() = repo.isLoggedIn
}

class GetHomeDataUseCase @Inject constructor(
    private val users: UserRepository,
    private val accounts: AccountRepository
) {
    suspend operator fun invoke() = HomeData(users.getUser(), accounts.getAccounts())
}
