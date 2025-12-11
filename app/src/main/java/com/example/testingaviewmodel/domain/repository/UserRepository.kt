package com.example.testingaviewmodel.domain.repository
class UserRepository {
    suspend fun getUserName():String{
        return "Real Name"
    }

    suspend fun doubleTheNumber(num:Int):Int{
        return num + num
    }
}