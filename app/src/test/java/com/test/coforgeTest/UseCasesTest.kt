package com.test.coforgeTest

import com.test.coforgeTest.domain.AccountRepository
import com.test.coforgeTest.domain.AuthRepository
import com.test.coforgeTest.domain.BankAccount
import com.test.coforgeTest.domain.GetHomeDataUseCase
import com.test.coforgeTest.domain.HomeData
import com.test.coforgeTest.domain.LoginResult
import com.test.coforgeTest.domain.LoginUseCase
import com.test.coforgeTest.domain.User
import com.test.coforgeTest.domain.UserRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.invoke
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UseCasesTest {
    private val auth = mockk<AuthRepository>()

    @Test
    fun blankUsernameIsRejected() = runTest {
        val result = LoginUseCase(auth)("", "Password123")
        assertTrue(result is LoginResult.Error)
        coVerify(exactly = 0) { auth.login(any(), any()) }
    }

    @Test
    fun validCredentialsSucceed() = runTest {
        coEvery { auth.login("testuser", "Password123") } returns true
        assertEquals(LoginResult.Success, LoginUseCase(auth)("testuser", "Password123"))
    }

    @Test
    fun homeDataCombinesUserAndAccounts() = runTest {
        val user = User("A", "a", "a@x.com")
        val accounts = listOf(BankAccount("Savings", "1", 100))
        val users = mockk<UserRepository> { coEvery { getUser() } returns user }
        val repo = mockk<AccountRepository> { every { getAccounts() } returns accounts }
        assertEquals(HomeData(user, accounts), GetHomeDataUseCase(users, repo)())
    }
}