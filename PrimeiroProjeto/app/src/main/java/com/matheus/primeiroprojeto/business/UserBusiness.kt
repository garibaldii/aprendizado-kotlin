package com.matheus.primeiroprojeto.business

class UserBusiness {

    fun checkCredentials(email: String, password: String): Boolean {
        return email.isNotEmpty() && password.isNotEmpty()

    }
}