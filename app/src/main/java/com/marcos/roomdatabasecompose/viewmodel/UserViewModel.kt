package com.marcos.roomdatabasecompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.marcos.roomdatabasecompose.room.dao.UserDao
import com.marcos.roomdatabasecompose.room.entities.User
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UserViewModel(private val dao: UserDao): ViewModel() {

    val users = dao.getAllUsers()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    fun addUser(name: String){
        viewModelScope.launch {
            dao.insert(User(name = name))
        }
    }

    fun removeUser(user: User){
        viewModelScope.launch {
            dao.delete(user)
        }
    }

}