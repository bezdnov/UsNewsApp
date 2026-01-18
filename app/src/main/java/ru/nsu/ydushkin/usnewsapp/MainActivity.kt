package ru.nsu.ydushkin.usnewsapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import ru.nsu.ydushkin.usnewsapp.databinding.ActivityMainBinding
import ru.nsu.ydushkin.usnewsapp.data.local.AuthDataSource
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import android.widget.Toast

// MainActivity <=> RegisterActivity => NewsFeedActivity <=> ViewNewsActivity
// Он же Login Activity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with (binding) {

            btnLogin.setOnClickListener {
                val email = etEmail.text.toString()
                val password = etPassword.text.toString()
                val authDataSource = AuthDataSource()

                lifecycleScope.launch {
                    val result = authDataSource.login(email, password)

                    result.onSuccess {
                        // navigate to NewsFeedActivity
                        startActivity(
                            Intent(this@MainActivity, NewsFeedActivity::class.java)
                        )
                        finish()
                    }.onFailure { error ->
                        Toast.makeText(
                            this@MainActivity,
                            error.message ?: "Login failed",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }

            btnRedirectToRegister.setOnClickListener {
                val intent = Intent(this@MainActivity, RegisterActivity::class.java)
                startActivity(intent)
            }
        }
    }
}