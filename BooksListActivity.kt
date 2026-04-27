package com.example.pro

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BooksListActivity : AppCompatActivity() {

    private lateinit var book1: LinearLayout
    private lateinit var book2: LinearLayout
    private lateinit var book3: LinearLayout
    private lateinit var tvCategoryTitle: TextView
    private lateinit var img1: ImageView
    private lateinit var img2: ImageView
    private lateinit var img3: ImageView
    private lateinit var title1: TextView
    private lateinit var title2: TextView
    private lateinit var title3: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_list)

        tvCategoryTitle = findViewById(R.id.tvCategoryTitle)
        book1 = findViewById(R.id.book1)
        book2 = findViewById(R.id.book2)
        book3 = findViewById(R.id.book3)

        img1 = findViewById(R.id.imgBook1)
        img2 = findViewById(R.id.imgBook2)
        img3 = findViewById(R.id.imgBook3)

        title1 = findViewById(R.id.tvBook1)
        title2 = findViewById(R.id.tvBook2)
        title3 = findViewById(R.id.tvBook3)

        val category = intent.getStringExtra("CATEGORY") ?: ""

        tvCategoryTitle.text = "$category Books"

        showBooksForCategory(category)
    }

    private fun showBooksForCategory(category: String) {
        when (category) {
            "Fiction" -> {
                img1.setImageResource(R.drawable.b1)
                title1.text = "The Great Adventure"

                img2.setImageResource(R.drawable.b2)
                title2.text = "Mystic River"

                img3.setImageResource(R.drawable.b3)
                title3.text = "Dreamland"
            }

            "Science" -> {
                img1.setImageResource(R.drawable.b1)
                title1.text = "Physics Made Easy"

                img2.setImageResource(R.drawable.b2)
                title2.text = "The Universe Within"

                img3.setImageResource(R.drawable.b3)
                title3.text = "Space Explorers"
            }

            "Technology" -> {
                img1.setImageResource(R.drawable.b1)
                title1.text = "AI Revolution"

                img2.setImageResource(R.drawable.b2)
                title2.text = "Coding the Future"

                img3.setImageResource(R.drawable.b3)
                title3.text = "Digital World"
            }
        }
        // Romance, History, Mystery can be added the same way
    }
}
