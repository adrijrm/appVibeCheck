package com.vibecheck.app.ui.splash

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.vibecheck.app.R
import com.vibecheck.app.databinding.ActivitySplashBinding
import com.vibecheck.app.ui.auth.LoginActivity
import com.vibecheck.app.ui.map.MainActivity
import com.vibecheck.app.utils.SessionManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    private lateinit var b: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.splashCard.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in_up))

        b.btnExplore.setOnClickListener { goNext() }

        b.btnDemo.setOnClickListener {
            SessionManager.loginAsDemo()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        // Auto-skip after 5s if already logged in
        if (SessionManager.isLoggedIn) {
            lifecycleScope.launch { delay(1500); goNext() }
        }
    }

    private fun goNext() {
        val dest = if (SessionManager.isLoggedIn) MainActivity::class.java
                   else LoginActivity::class.java
        startActivity(Intent(this, dest))
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }
}
