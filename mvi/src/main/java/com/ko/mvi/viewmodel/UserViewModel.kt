package com.ko.mvi.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ko.mvi.intent.UserIntent
import com.ko.mvi.state.UserState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class UserViewModel: ViewModel() {
    private val _state = MutableStateFlow(UserState())
    val state: StateFlow<UserState> = _state

    fun processIntent(intent: UserIntent){
        when(intent){
            UserIntent.LoadUser -> {
                _state.value = UserState(1, "ko")
            }
        }
    }
}