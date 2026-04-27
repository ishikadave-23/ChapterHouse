package com.example.pro

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BookDetailsActivity : AppCompatActivity() {

    private lateinit var imgBook: ImageView
    private lateinit var txtTitle: TextView
    private lateinit var txtAuthor: TextView
    private lateinit var txtPrice: TextView
    private lateinit var txtDescription: TextView
    private lateinit var btnAddToCart: Button
    private lateinit var btnAddToWishlist: Button
    private lateinit var btnBack: ImageButton

    private lateinit var dbHelper: BookDatabaseHelper

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_details)

        dbHelper = BookDatabaseHelper(this)

        // Initialize views
        imgBook = findViewById(R.id.imgBook)
        txtTitle = findViewById(R.id.txtTitle)
        txtAuthor = findViewById(R.id.txtAuthor)
        txtPrice = findViewById(R.id.txtPrice)
        txtDescription = findViewById(R.id.txtDescription)
        btnAddToCart = findViewById(R.id.btnAddToCart)
        btnAddToWishlist = findViewById(R.id.btnAddToWishlist)
        btnBack = findViewById(R.id.btnBack)

        // Get data from Intent
        val title = intent.getStringExtra("title") ?: ""
        val author = intent.getStringExtra("author") ?: ""
        val price = intent.getDoubleExtra("price", 0.0)
        val imageRes = intent.getIntExtra("image", R.drawable.book_placeholder)

        // Set data
        txtTitle.text = title
        txtAuthor.text = author
        txtPrice.text = "₹$price"
        imgBook.setImageResource(imageRes)
        txtDescription.text =
            "A detailed description about the book '$title'. Enjoy reading!"

        // Add to Cart
        btnAddToCart.setOnClickListener {
            dbHelper.insertCartItem(title, author, price, imageRes)
            Toast.makeText(this, "Added to Cart 🛒", Toast.LENGTH_SHORT).show()
        }

        // Back button
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Add to Wishlist
        btnAddToWishlist.setOnClickListener {
            if (dbHelper.isBookInWishlist(title)) {
                Toast.makeText(this, "Already in Wishlist ❤️", Toast.LENGTH_SHORT).show()
            } else {
                dbHelper.insertWishlistItem(title, author, price, imageRes)
                Toast.makeText(this, "Added to Wishlist ❤️", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
