package com.example.architectures.ui.main

import com.example.architectures.data.model.User

interface MainContract {

    interface View {
        fun showLoading()
        fun hideLoading()
        fun showUsers(users: List<User>)
        fun showUserAdded(newUser: User)
        fun showError(message: String)
    }


    interface Presenter {
        fun attachView(view: View)
        fun detachView()
        fun loadUsers()
        fun addUser(name: String)
    }
}