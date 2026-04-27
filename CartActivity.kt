package com.example.pro

import android.annotation.SuppressLint
import android.content.Intent
import android.database.Cursor
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {

    private lateinit var dbHelper: BookDatabaseHelper
    private lateinit var cartContainer: LinearLayout
    private lateinit var btnClearCart: Button
    private lateinit var btnCheckout: Button
    private lateinit var tvTotalAmount: TextView

    private var totalPrice = 0.0

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        dbHelper = BookDatabaseHelper(this)
        cartContainer = findViewById(R.id.cartContainer)
        btnClearCart = findViewById(R.id.btnClearCart)
        btnCheckout = findViewById(R.id.btnCheckout)
        tvTotalAmount = findViewById(R.id.tvTotalAmount)

        loadCartItems()

        btnClearCart.setOnClickListener {
            dbHelper.clearTable(BookDatabaseHelper.TABLE_CART)
            loadCartItems()
            Toast.makeText(this, "Cart cleared 🗑", Toast.LENGTH_SHORT).show()
        }

        btnCheckout.setOnClickListener {
            if (totalPrice > 0) {
                val intent = Intent(this, PaymentActivity::class.java)
                intent.putExtra("total_amount", totalPrice)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Your cart is empty.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadCartItems() {
        cartContainer.removeAllViews()
        totalPrice = 0.0

        val cursor: Cursor = dbHelper.getAllCartItems()

        if (cursor.count == 0) {
            Toast.makeText(this, "Cart is empty 🛒", Toast.LENGTH_SHORT).show()
            tvTotalAmount.text = "Total: ₹0.00"
            btnCheckout.isEnabled = false
            cursor.close()
            return
        } else {
            btnCheckout.isEnabled = true
        }

        val inflater = LayoutInflater.from(this)

        while (cursor.moveToNext()) {
            val title =
                cursor.getString(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_TITLE))
            val author =
                cursor.getString(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_AUTHOR))
            val price =
                cursor.getDouble(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_PRICE))
            val imageRes =
                cursor.getInt(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_IMAGE))

            totalPrice += price

            val itemView = inflater.inflate(R.layout.item_cart, cartContainer, false)

            val imgBook = itemView.findViewById<ImageView>(R.id.imgCartBook)
            val tvTitle = itemView.findViewById<TextView>(R.id.tvCartTitle)
            val tvAuthor = itemView.findViewById<TextView>(R.id.tvCartAuthor)
            val tvPrice = itemView.findViewById<TextView>(R.id.tvCartPrice)
            val btnRemove = itemView.findViewById<Button>(R.id.btnRemoveCart)

            imgBook.setImageResource(imageRes)
            tvTitle.text = title
            tvAuthor.text = author
            tvPrice.text = "₹$price"

            btnRemove.setOnClickListener {
                dbHelper.deleteItem(BookDatabaseHelper.TABLE_CART, title)
                Toast.makeText(this, "Removed from Cart 🗑", Toast.LENGTH_SHORT).show()
                loadCartItems()
            }

            cartContainer.addView(itemView)
        }

        cursor.close()

        tvTotalAmount.text = "Total: ₹${String.format("%.2f", totalPrice)}"
    }
}
