package com.vibecheck.app.utils

import com.vibecheck.app.data.model.DemoData
import com.vibecheck.app.data.model.DemoUser

object SessionManager {
    private var _loggedIn = false
    private var _user: DemoUser? = null

    val isLoggedIn get() = _loggedIn
    val currentUser get() = _user

    /** Demo login — accepts any email with password "demo123" or the preset demo credentials */
    fun login(email: String, password: String): Boolean {
        return if (password == "demo123" || (email == "ana@demo.com" && password == "1234")) {
            _loggedIn = true
            _user = DemoData.DEMO_USER.copy(email = email)
            true
        } else false
    }

    /** One-tap demo login */
    fun loginAsDemo() {
        _loggedIn = true
        _user = DemoData.DEMO_USER
    }

    fun logout() {
        _loggedIn = false
        _user = null
    }
}
