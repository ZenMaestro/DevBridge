package com.devbridge.app.data

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

data class User(val id: String, val name: String, val email: String)

object AuthManager {
    var currentUser by mutableStateOf<User?>(null)

    fun login(email: String, password: String): Boolean {
        // simple mock validation
        if (email.contains("@") && password.length >= 4) {
            currentUser = User(id = "1", name = "Demo User", email = email)
            return true
        }
        return false
    }

    fun register(name: String, email: String, password: String): Boolean {
        if (name.isNotBlank() && email.contains("@") && password.length >= 6) {
            currentUser = User(id = "2", name = name, email = email)
            return true
        }
        return false
    }

    fun signOut() {
        currentUser = null
    }
}
