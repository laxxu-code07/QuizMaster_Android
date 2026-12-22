package com.mie.quizmaster_android.ui.auth

import androidx.lifecycle.ViewModel
import com.mie.quizmaster_android.data.model.UserModel
import com.mie.quizmaster_android.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AuthUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class AuthViewModel(
    private val repository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun login(email: String, password: String, onSuccess: () -> Unit) {
        if (email.isBlank() || password.isBlank()) {
            _uiState.value = AuthUiState(errorMessage = "Please fill in all fields")
            return
        }

        _uiState.value = AuthUiState(isLoading = true)
        repository.login(email, password) { success, message ->
            if (success) {
                _uiState.value = AuthUiState(isSuccess = true, successMessage = message)
                onSuccess()
            } else {
                _uiState.value = AuthUiState(errorMessage = message)
            }
        }
    }

    fun register(email: String, password: String, firstName: String, lastName: String, contact: String, onSuccess: () -> Unit) {
        if (email.isBlank() || password.isBlank() || firstName.isBlank()) {
            _uiState.value = AuthUiState(errorMessage = "Please fill in required fields")
            return
        }

        _uiState.value = AuthUiState(isLoading = true)
        repository.register(email, password) { success, message, userId ->
            if (success && userId.isNotEmpty()) {
                val userModel = UserModel(
                    id = userId,
                    email = email,
                    firstName = firstName,
                    lastName = lastName,
                    contact = contact
                )
                repository.addUserToDatabase(userId, userModel) { dbSuccess, dbMessage ->
                    if (dbSuccess) {
                        _uiState.value = AuthUiState(isSuccess = true, successMessage = dbMessage)
                        onSuccess()
                    } else {
                        _uiState.value = AuthUiState(errorMessage = dbMessage)
                    }
                }
            } else {
                _uiState.value = AuthUiState(errorMessage = message)
            }
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState()
    }
}
