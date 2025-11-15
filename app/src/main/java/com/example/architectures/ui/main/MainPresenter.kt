package com.example.architectures.ui.main


import com.example.architectures.data.respository.UserRepository
import kotlinx.coroutines.*

class MainPresenter(
    private val repository: UserRepository
) : MainContract.Presenter {

    private var view: MainContract.View? = null
    private val presenterScope = CoroutineScope(Dispatchers.Main + SupervisorJob())

    override fun attachView(view: MainContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
        presenterScope.cancel()
    }


    override fun loadUsers() {
        view?.showLoading()
        presenterScope.launch {
            try {
                val users = repository.getUsers()

                view?.hideLoading()
                view?.showUsers(users)

            } catch (e: Exception) {
                view?.hideLoading()
                view?.showError(e.message ?: "Error de red")
            }
        }
    }


    override fun addUser(name: String) {
        if (name.isBlank()) {
            view?.showError("El nombre no puede estar vacío")
            return
        }

        view?.showLoading()
        presenterScope.launch {
            try {
                val newUser = repository.addUser(name)
                view?.hideLoading()
                view?.showUserAdded(newUser)
            } catch (e: Exception) {
                view?.hideLoading()
                view?.showError("Error al añadir usuario")
            }
        }
    }
}