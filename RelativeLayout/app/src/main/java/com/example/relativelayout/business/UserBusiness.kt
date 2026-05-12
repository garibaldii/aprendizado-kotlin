package com.example.relativelayout.business

class UserBusiness {

    fun checkCredentials(name: String, surname: String): Boolean {
        return name.isNotEmpty() && surname.isNotEmpty()

    }
}