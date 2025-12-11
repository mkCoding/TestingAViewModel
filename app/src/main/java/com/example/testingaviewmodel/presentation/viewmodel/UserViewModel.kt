package com.example.testingaviewmodel.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testingaviewmodel.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UserViewModel (
    private val repository: UserRepository
): ViewModel(){
    private val _name = MutableStateFlow<String>("")
    val name: StateFlow<String> = _name

    private val _error = MutableStateFlow<String>("")
    val error: StateFlow<String> = _error

    // hold number
    private val _number = MutableStateFlow<Int>(0)
    val number: StateFlow<Int> = _number

    fun loadName(){
        viewModelScope.launch {
            val result = repository.getUserName()
            _name.value = result
        }
    }

    fun loadNumber(){
        viewModelScope.launch() {
            val result = repository.doubleTheNumber(6)
            _number.value = result
        }
    }

    fun validateName(input:String){
        if(input.isEmpty()){
            _error.value = "invalid name"
        }else{
            _error.value=""
            _name.value = input
        }
    }
}