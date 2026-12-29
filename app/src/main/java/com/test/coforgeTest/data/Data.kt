package com.test.coforgeTest.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.test.coforgeTest.domain.AccountRepository
import com.test.coforgeTest.domain.AuthRepository
import com.test.coforgeTest.domain.BankAccount
import com.test.coforgeTest.domain.User
import com.test.coforgeTest.domain.UserRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.map
import retrofit2.http.GET
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore("session")
private val LOGGED_IN = booleanPreferencesKey("logged_in")

data class UserDto(val name: String?, val username: String?, val email: String?)
fun UserDto.toDomain() = User(name.orEmpty(), username.orEmpty(), email.orEmpty())

interface UserApiService {
    @GET("users") suspend fun getUsers(): List<UserDto>
}

@Singleton
class AuthRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : AuthRepository {
    override val isLoggedIn = context.dataStore.data.map { it[LOGGED_IN] ?: false }

    override suspend fun login(username: String, password: String): Boolean {
        val valid = username == "testuser" && password == "Password123"
        if (valid) context.dataStore.edit { it[LOGGED_IN] = true }
        return valid
    }

    override suspend fun logout() {
        context.dataStore.edit { it.clear() }
    }
}

class UserRepositoryImpl @Inject constructor(private val api: UserApiService) : UserRepository {
    override suspend fun getUser(): User =
        api.getUsers().firstOrNull()?.toDomain() ?: error("No customer found")
}

/** Local mock data: the API has no banking information. */
class MockAccountRepository @Inject constructor() : AccountRepository {
    override fun getAccounts() = listOf(
        BankAccount("Savings", "**** 1024", 1_245_050),
        BankAccount("Current", "**** 2048", 384_025),
        BankAccount("Fixed Deposit", "**** 4096", 5_000_000)
    )
}
