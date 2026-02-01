package com.ko.mvp.presenter

import com.ko.mvp.model.User
import com.ko.mvp.view.MainView

class MainPresenter(private val view: MainView) {

    fun loadUser(){
        val user = User(1, "KO")
        view.showUser(user)
    }
}