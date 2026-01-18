package ru.nsu.ydushkin.usnewsapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import ru.nsu.ydushkin.usnewsapp.data.local.AuthDataSource
import ru.nsu.ydushkin.usnewsapp.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        with (binding) {
            btnRedirectToLogin.setOnClickListener {
                val intent = Intent(this@RegisterActivity, MainActivity::class.java)
                startActivity(intent)
            }

            btnRegister.setOnClickListener {
                val email = etEmail.text.toString()
                val password = etPassword.text.toString()
                val name = etName.text.toString()

                val authDataSource = AuthDataSource()

                lifecycleScope.launch {
                    val result = authDataSource.register(email, password, name)

                    result.onSuccess {
                        // navigate to NewsFeedActivity
                        startActivity(
                            Intent(this@RegisterActivity, NewsFeedActivity::class.java)
                        )
                        finish()
                    }.onFailure { error ->
                        Toast.makeText(
                            this@RegisterActivity,
                            error.message ?: "Register failed",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }
    }
}