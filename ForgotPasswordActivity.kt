package com.example.pro

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ForgotPasswordActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etNewPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnResetPassword: Button
    private lateinit var btnBackToLogin: Button
    private lateinit var databaseHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        databaseHelper = DatabaseHelper(this)

        // Initialize views
        etEmail = findViewById(R.id.etEmail)
        etNewPassword = findViewById(R.id.etNewPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnResetPassword = findViewById(R.id.btnResetPassword)
        btnBackToLogin = findViewById(R.id.btnBackToLogin)

        // Reset password click
        btnResetPassword.setOnClickListener {
            resetPassword()
        }

        // Back to login click
        btnBackToLogin.setOnClickListener {
            startActivity(
                Intent(this@ForgotPasswordActivity, LoginActivity::class.java)
            )
            finish()
        }
    }

    private fun resetPassword() {
        val email = etEmail.text.toString().trim()
        val newPassword = etNewPassword.text.toString().trim()
        val confirmPassword = etConfirmPassword.text.toString().trim()

        if (email.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
            showToast("Please fill all fields")
            return
        }

        if (newPassword != confirmPassword) {
            showToast("Passwords do not match")
            return
        }

        if (!databaseHelper.checkEmailExists(email)) {
            showToast("Email not found. Please register first.")
            return
        }

        val isUpdated = databaseHelper.updatePassword(email, newPassword)
        if (isUpdated) {
            showToast("Password reset successfully!")
            startActivity(
                Intent(this@ForgotPasswordActivity, LoginActivity::class.java)
            )
            finish()
        } else {
            showToast("Failed to reset password. Try again.")
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
