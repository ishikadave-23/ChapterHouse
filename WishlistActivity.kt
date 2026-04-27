package com.example.pro

import android.database.Cursor
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class WishlistActivity : AppCompatActivity() {

    private lateinit var dbHelper: BookDatabaseHelper
    private lateinit var wishlistContainer: LinearLayout
    private lateinit var tvEmptyWishlist: TextView
    private lateinit var btnBack: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wishlist)

        // Initialize views
        dbHelper = BookDatabaseHelper(this)
        wishlistContainer = findViewById(R.id.wishlistContainer)
        tvEmptyWishlist = findViewById(R.id.tvEmptyWishlist)
        btnBack = findViewById(R.id.btnBack)

        // Back button
        btnBack.setOnClickListener { onBackPressed() }

        // Load wishlist items
        loadWishlistItems()
    }

    private fun loadWishlistItems() {
        wishlistContainer.removeAllViews()

        val cursor: Cursor = dbHelper.getAllWishlistItems()

        if (cursor.count == 0) {
            tvEmptyWishlist.visibility = View.VISIBLE
            wishlistContainer.visibility = View.GONE
            cursor.close()
            return
        } else {
            tvEmptyWishlist.visibility = View.GONE
            wishlistContainer.visibility = View.VISIBLE
        }

        val inflater = LayoutInflater.from(this)

        while (cursor.moveToNext()) {
            val title = cursor.getString(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_TITLE))
            val author = cursor.getString(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_AUTHOR))
            val price = cursor.getDouble(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_PRICE))
            val imageRes = cursor.getInt(cursor.getColumnIndexOrThrow(BookDatabaseHelper.COLUMN_IMAGE))

            val itemView = inflater.inflate(R.layout.item_wishlist, wishlistContainer, false)

            val imgBook: ImageView = itemView.findViewById(R.id.imgWishlistBook)
            val tvTitle: TextView = itemView.findViewById(R.id.tvWishlistTitle)
            val tvAuthor: TextView = itemView.findViewById(R.id.tvWishlistAuthor)
            val tvPrice: TextView = itemView.findViewById(R.id.tvWishlistPrice)
            val btnRemove: Button = itemView.findViewById(R.id.btnRemoveWishlist)

            imgBook.setImageResource(imageRes)
            tvTitle.text = title
            tvAuthor.text = author
            tvPrice.text = "₹$price"

            btnRemove.setOnClickListener {
                dbHelper.deleteItem(BookDatabaseHelper.TABLE_WISHLIST, title)
                Toast.makeText(this, "Removed from Wishlist 🗑", Toast.LENGTH_SHORT).show()
                loadWishlistItems() // refresh list
            }

            wishlistContainer.addView(itemView)
        }

        cursor.close()
    }
}
