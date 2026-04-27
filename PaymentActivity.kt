package com.example.pro

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {

    private lateinit var tvTotalAmount: TextView
    private lateinit var btnPayNow: Button
    private lateinit var btnBackHome: Button
    private lateinit var layoutPayment: LinearLayout
    private lateinit var layoutSuccess: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        tvTotalAmount = findViewById(R.id.tvTotalAmount)
        btnPayNow = findViewById(R.id.btnPayNow)
        btnBackHome = findViewById(R.id.btnBackHome)
        layoutPayment = findViewById(R.id.layoutPayment)
        layoutSuccess = findViewById(R.id.layoutSuccess)

        // Get total amount from intent
        val totalAmount = intent.getDoubleExtra("total_amount", 0.0)
        tvTotalAmount.text = "Total: ₹${String.format("%.2f", totalAmount)}"

        // Pay Now button
        btnPayNow.setOnClickListener {
            layoutPayment.visibility = View.GONE
            layoutSuccess.visibility = View.VISIBLE
        }

        // Back to Home button
        btnBackHome.setOnClickListener {
            val intent = Intent(this@PaymentActivity, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
            finish()
        }
    }
}
