package com.ko.mvi.intent

sealed class UserIntent {
    object LoadUser: UserIntent()
}