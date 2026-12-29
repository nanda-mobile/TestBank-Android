package com.test.coforgeTest.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.test.coforgeTest.domain.AuthRepository
import com.test.coforgeTest.domain.CheckAuthUseCase
import com.test.coforgeTest.domain.GetHomeDataUseCase
import com.test.coforgeTest.domain.HomeData
import com.test.coforgeTest.domain.LoginResult
import com.test.coforgeTest.domain.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

@HiltViewModel
class SplashViewModel @Inject constructor(checkAuth: CheckAuthUseCase) : ViewModel() {
    private val _loggedIn = MutableStateFlow<Boolean?>(null)
    val loggedIn = _loggedIn.asStateFlow()
    init {
        viewModelScope.launch {
            delay(5000)
            _loggedIn.value = checkAuth.isLoggedIn.first()
        }
    }
}

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val error: String? = null,
    val loading: Boolean = false
)

@HiltViewModel
class LoginViewModel @Inject constructor(private val login: LoginUseCase) : ViewModel() {
    private val _state = MutableStateFlow(LoginUiState())
    val state = _state.asStateFlow()
    private val _success = Channel<Unit>(Channel.BUFFERED)
    val success = _success.receiveAsFlow()

    fun onUsername(v: String) = _state.update { it.copy(username = v, error = null) }
    fun onPassword(v: String) = _state.update { it.copy(password = v, error = null) }

    fun submit() {
        if (_state.value.loading) return
        _state.update { it.copy(loading = true) }
        viewModelScope.launch {
            when (val r = login(_state.value.username, _state.value.password)) {
                LoginResult.Success -> _success.send(Unit)
                is LoginResult.Error -> _state.update { it.copy(error = r.message, loading = false) }
            }
        }
    }
}

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val data: HomeData) : HomeUiState
    data class Error(val message: String) : HomeUiState
}

@HiltViewModel
class HomeViewModel @Inject constructor(private val getHome: GetHomeDataUseCase) : ViewModel() {
    private val _state = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val state = _state.asStateFlow()
    init { load() }

    fun load() {
        _state.value = HomeUiState.Loading
        viewModelScope.launch {
            _state.value = try {
                HomeUiState.Success(getHome())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                HomeUiState.Error("Could not load your details. Check your connection.")
            }
        }
    }
}

@HiltViewModel
class ProfileViewModel @Inject constructor(private val auth: AuthRepository) : ViewModel() {
    private val _loggedOut = Channel<Unit>(Channel.BUFFERED)
    val loggedOut = _loggedOut.receiveAsFlow()
    fun logout() {
        viewModelScope.launch {
            auth.logout()
            _loggedOut.send(Unit)
        }
    }
}
