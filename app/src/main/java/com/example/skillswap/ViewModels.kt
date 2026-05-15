package com.example.skillswap

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

sealed class UIState<out T> {

    object Idle : UIState<Nothing>()

    object Loading : UIState<Nothing>()

    data class Success<T>(
        val data: T
    ) : UIState<T>()

    data class Error(
        val message: String
    ) : UIState<Nothing>()
}

class AuthViewModel : ViewModel() {

    private val repository = FirebaseRepository()

    private val _authState =
        MutableStateFlow<UIState<String>>(UIState.Idle)

    val authState: StateFlow<UIState<String>> =
        _authState

    fun registerUser(
        name: String,
        email: String,
        password: String,
        skillsOffered: List<String>,
        skillsWanted: List<String>
    ) {

        _authState.value = UIState.Loading

        repository.registerUser(
            email,
            password,

            onSuccess = { userId ->

                val user = User(
                    userId = userId,
                    name = name,
                    email = email,
                    skills = skillsOffered

                )

                repository.createUserProfile(

                    user = user,

                    onSuccess = {

                        _authState.value =
                            UIState.Success("User Registered Successfully")
                    },

                    onFailure = { error ->

                        _authState.value =
                            UIState.Error(error)
                    }
                )
            },

            onFailure = { error ->

                _authState.value =
                    UIState.Error(error)
            }
        )
    }
}