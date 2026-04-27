package com.example.pro

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    private lateinit var etFullName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var tvLogin: TextView
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        databaseHelper = DatabaseHelper(this)
        initViews()
        setClickListeners()
    }

    private fun initViews() {
        etFullName = findViewById(R.id.etFullName)
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnRegister = findViewById(R.id.btnRegister)
        tvLogin = findViewById(R.id.tvLogin)
    }

    private fun setClickListeners() {
        btnRegister.setOnClickListener { registerUser() }
        tvLogin.setOnClickListener { goToLogin() }
    }

    private fun registerUser() {
        val fullName = etFullName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()

        when {
            fullName.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() -> {
                showToast("Please fill all fields")
                return
            }
            password != confirmPassword -> {
                showToast("Passwords do not match")
                return
            }
            password.length < 6 -> {
                showToast("Password must be at least 6 characters")
                return
            }
            databaseHelper.checkEmailExists(email) -> {
                showToast("Email already registered")
                return
            }
        }

        if (databaseHelper.addUser(email, password, fullName)) {
            showToast("Registration successful!")

            // ✅ Save user details in SharedPreferences for profile use
            val prefs: SharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE)
            with(prefs.edit()) {
                putString("name", fullName)
                putString("email", email)
                putString("password", password)
                apply()
            }

            // ✅ Redirect to Login page
            goToLogin()
        } else {
            showToast("Registration failed. Try again.")
        }
    }

    private fun goToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
