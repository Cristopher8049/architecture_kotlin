package com.example.architectures.ui.main


import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import com.example.architectures.data.api.RetrofitClient
import com.example.architectures.data.model.User
import com.example.architectures.data.respository.UserRepository

class MainActivity : ComponentActivity(), MainContract.View {

    private lateinit var presenter: MainContract.Presenter

    private val _usersState = mutableStateOf<List<User>>(emptyList())
    val usersState: State<List<User>> = _usersState

    private val _loadingState = mutableStateOf(false)
    val loadingState: State<Boolean> = _loadingState

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val apiService = RetrofitClient.instance
        val repository = UserRepository(apiService)
        presenter = MainPresenter(repository)

        presenter.attachView(this)

        setContent {

                    UserScreen(
                        users = usersState.value,
                        isLoading = loadingState.value,
                        onLoadClick = { presenter.loadUsers() },
                        onAddUserClick = { name -> presenter.addUser(name) }
                    )


        }
    }

    override fun onDestroy() {
        presenter.detachView()
        super.onDestroy()
    }


    override fun showLoading() {
        _loadingState.value = true
    }

    override fun hideLoading() {
        _loadingState.value = false
    }

    override fun showUsers(users: List<User>) {
        _usersState.value = users
    }

    override fun showUserAdded(newUser: User) {
        _usersState.value = _usersState.value + newUser
        Toast.makeText(this, "${newUser.name} añadido!", Toast.LENGTH_SHORT).show()
    }

    override fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}