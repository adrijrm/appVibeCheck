package com.vibecheck.app.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.vibecheck.app.R
import com.vibecheck.app.databinding.ActivityLoginBinding
import com.vibecheck.app.ui.map.MainActivity
import com.vibecheck.app.utils.SessionManager

class LoginActivity : AppCompatActivity() {

    private lateinit var b: ActivityLoginBinding
    private var isLogin = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.card.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in_up))

        setupTabs()

        // One-tap demo button
        b.btnDemo.setOnClickListener {
            SessionManager.loginAsDemo()
            enterApp()
        }

        // Email login
        b.btnLogin.setOnClickListener {
            val email = b.etEmail.text.toString().trim()
            val pass  = b.etPass.text.toString()
            if (email.isEmpty() || pass.isEmpty()) { showError("Completa los campos"); return@setOnClickListener }
            if (SessionManager.login(email, pass)) {
                enterApp()
            } else {
                showError("Contraseña incorrecta. Usa: demo123")
            }
        }

        // Register — in demo mode just log in
        b.btnRegister.setOnClickListener {
            val name  = b.etRegName.text.toString().trim()
            val email = b.etRegEmail.text.toString().trim()
            val pass  = b.etRegPass.text.toString()
            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) { showError("Completa todos los campos"); return@setOnClickListener }
            // Demo: any registration works
            SessionManager.loginAsDemo()
            enterApp()
        }
    }

    private fun setupTabs() {
        b.tabLogin.setOnClickListener {
            isLogin = true
            b.tabLogin.isSelected    = true
            b.tabRegister.isSelected = false
            b.layoutLogin.visibility    = View.VISIBLE
            b.layoutRegister.visibility = View.GONE
            b.tvError.visibility = View.GONE
        }
        b.tabRegister.setOnClickListener {
            isLogin = false
            b.tabRegister.isSelected = true
            b.tabLogin.isSelected    = false
            b.layoutRegister.visibility = View.VISIBLE
            b.layoutLogin.visibility    = View.GONE
            b.tvError.visibility = View.GONE
        }
    }

    private fun enterApp() {
        startActivity(Intent(this, MainActivity::class.java))
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }

    private fun showError(msg: String) {
        b.tvError.text = msg
        b.tvError.visibility = View.VISIBLE
    }
}
