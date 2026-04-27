package com.example.pro

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toolbar: Toolbar
    private lateinit var searchView: SearchView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_view)
        toolbar = findViewById(R.id.toolbar)
        searchView = findViewById(R.id.searchView)

        setSupportActionBar(toolbar)

        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Navigation Drawer
        navigationView.setNavigationItemSelectedListener { item ->
            when (item.title.toString()) {
                "Home" -> startActivity(Intent(this, MainActivity::class.java))
                "Categories" -> startActivity(Intent(this, CategoriesActivity::class.java))
                "Wishlist" -> startActivity(Intent(this, WishlistActivity::class.java))
                "Rating" -> startActivity(Intent(this, RatingActivity::class.java))
                "Cart" -> startActivity(Intent(this, CartActivity::class.java))
                "Profile" -> startActivity(Intent(this, ProfileActivity::class.java))
            }
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // Book Buttons
        val btnBook1: Button = findViewById(R.id.btnBook1)
        val btnBook2: Button = findViewById(R.id.btnBook2)
        val btnBook3: Button = findViewById(R.id.btnBook3)
        val btnBook4: Button = findViewById(R.id.btnBook4)
        val btnBook5: Button = findViewById(R.id.btnBook5)
        val btnBook6: Button = findViewById(R.id.btnBook6)
        val btnBook7: Button = findViewById(R.id.btnBook7)
        val btnBook8: Button = findViewById(R.id.btnBook8)
        val btnBook9: Button = findViewById(R.id.btnBook9)
        val btnBook10: Button = findViewById(R.id.btnBook10)
        val btnBook11: Button = findViewById(R.id.btnBook11)
        val btnBook12: Button = findViewById(R.id.btnBook12)

        btnBook1.setOnClickListener {
            openBookDetails(
                "The Silent Sea",
                "Clive Cussler",
                "A thrilling tale of a lost treasure ship and a deadly conspiracy beneath the waves.",
                399.0,
                R.drawable.b1
            )
        }

        btnBook2.setOnClickListener {
            openBookDetails(
                "Atomic Habits",
                "James Clear",
                "Learn how small habits can compound into remarkable results.",
                899.0,
                R.drawable.b2
            )
        }

        btnBook3.setOnClickListener {
            openBookDetails(
                "The Alchemist",
                "Paulo Coelho",
                "A philosophical story about following your dreams.",
                699.0,
                R.drawable.b3
            )
        }

        btnBook4.setOnClickListener {
            openBookDetails(
                "Becoming",
                "Michelle Obama",
                "A deeply personal memoir.",
                1399.0,
                R.drawable.b4
            )
        }

        btnBook5.setOnClickListener {
            openBookDetails(
                "Harry Potter and the Sorcerer’s Stone",
                "J.K. Rowling",
                "The magical beginning of Harry Potter.",
                397.0,
                R.drawable.b5
            )
        }

        btnBook6.setOnClickListener {
            openBookDetails(
                "The Power of Now",
                "Eckhart Tolle",
                "A guide to spiritual enlightenment.",
                3909.0,
                R.drawable.b6
            )
        }

        btnBook7.setOnClickListener {
            openBookDetails(
                "Rich Dad Poor Dad",
                "Robert Kiyosaki",
                "Teaches the mindset of financial success.",
                309.0,
                R.drawable.b7
            )
        }

        btnBook8.setOnClickListener {
            openBookDetails(
                "The 7 Habits of Highly Effective People",
                "Stephen Covey",
                "Timeless principles for success.",
                399.0,
                R.drawable.b8
            )
        }

        btnBook9.setOnClickListener {
            openBookDetails(
                "Think Like a Monk",
                "Jay Shetty",
                "Train your mind for peace.",
                799.0,
                R.drawable.b9
            )
        }

        btnBook10.setOnClickListener {
            openBookDetails(
                "It Ends With Us",
                "Colleen Hoover",
                "A powerful love story.",
                699.0,
                R.drawable.b10
            )
        }

        btnBook11.setOnClickListener {
            openBookDetails(
                "The Psychology of Money",
                "Morgan Housel",
                "Lessons on wealth and happiness.",
                599.0,
                R.drawable.b11
            )
        }

        btnBook12.setOnClickListener {
            openBookDetails(
                "Wings of Fire",
                "A.P.J. Abdul Kalam",
                "Inspiring autobiography.",
                1399.0,
                R.drawable.b12
            )
        }

        // Search filter
        val buttons = arrayOf(
            btnBook1, btnBook2, btnBook3, btnBook4, btnBook5, btnBook6,
            btnBook7, btnBook8, btnBook9, btnBook10, btnBook11, btnBook12
        )

        val titles = arrayOf(
            "The Silent Sea", "Atomic Habits", "The Alchemist", "Becoming",
            "Harry Potter", "The Power of Now", "Rich Dad Poor Dad",
            "The 7 Habits", "Think Like a Monk",
            "It Ends With Us", "The Psychology of Money", "Wings of Fire"
        )

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false

            override fun onQueryTextChange(newText: String?): Boolean {
                val text = newText?.lowercase()?.trim() ?: ""

                buttons.forEachIndexed { index, button ->
                    button.visibility =
                        if (text.isEmpty() || titles[index].lowercase().contains(text))
                            View.VISIBLE else View.GONE
                }
                return true
            }
        })
    }

    private fun openBookDetails(
        title: String,
        author: String,
        description: String,
        price: Double,
        imageRes: Int
    ) {
        val intent = Intent(this, BookDetailsActivity::class.java)
        intent.putExtra("title", title)
        intent.putExtra("author", author)
        intent.putExtra("description", description)
        intent.putExtra("price", price)
        intent.putExtra("image", imageRes)
        startActivity(intent)
    }
}
