package com.example.pro

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class CategoriesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_categories)

        setupCategoryClickListeners()
        setupBackButton()
    }

    private fun setupBackButton() {
        val btnBack: ImageButton = findViewById(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun setupCategoryClickListeners() {

        findViewById<LinearLayout>(R.id.btnFiction)
            .setOnClickListener { openBooksActivity("Fiction") }

        findViewById<LinearLayout>(R.id.btnScience)
            .setOnClickListener { openBooksActivity("Science") }

        findViewById<LinearLayout>(R.id.btnTechnology)
            .setOnClickListener { openBooksActivity("Technology") }

        findViewById<LinearLayout>(R.id.btnRomance)
            .setOnClickListener { openBooksActivity("Romance") }

        findViewById<LinearLayout>(R.id.btnHistory)
            .setOnClickListener { openBooksActivity("History") }

        findViewById<LinearLayout>(R.id.btnMystery)
            .setOnClickListener { openBooksActivity("Mystery") }
    }

    private fun openBooksActivity(category: String) {
        val intent = Intent(this, BookActivity::class.java)
        intent.putExtra("CATEGORY_NAME", category)
        startActivity(intent)
    }
}
