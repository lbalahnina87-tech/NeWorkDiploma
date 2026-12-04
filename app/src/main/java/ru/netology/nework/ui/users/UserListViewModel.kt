package ru.netology.nework.ui.users

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import ru.netology.nework.domain.model.User

class UserListViewModel : ViewModel() {

    private val _state = MutableStateFlow(
        UserListUiState(
            users = initialUsers,
        ),
    )

    val state: StateFlow<UserListUiState> = _state.asStateFlow()

    private companion object {

        val initialUsers = listOf(
            User(1, "Adison Levin", "jgummerao"),
            User(2, "Livia Donin", "spinuiury"),
            User(3, "Lydia Westervelt", "lbragancaox"),
            User(4, "Kaylynn Mango", "smorrill8l"),
            User(5, "Leo Lipshutz", "tokenny8q"),
            User(6, "Vito Dobbs", "afruen83"),
            User(7, "Dulce Kenter", "thenaughannt"),
            User(8, "Lydia Levin", "gprends"),
            User(9, "Ryan Dias", "fsukbhansf2"),
            User(10, "Charlie Lipshutz", "charlie89"),
        )
    }
}