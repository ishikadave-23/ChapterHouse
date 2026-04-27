package com.example.pro

import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.method.LinkMovementMethod
import android.text.style.ClickableSpan
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class BookActivity : AppCompatActivity() {

    private var currentCategory: String? = null

    private val longDescriptions = arrayOf(
        arrayOf(
            "In a quiet, cobblestone village nestled between the gentle hills and a whispering forest, time moved as slowly and predictably as the turning of a page in a well-loved book. For young Leo, a dreamer with a heart full of maps and a head full of stories, this predictability was a cage...",
            "In a world meticulously governed by logic and routine, where the vibrant hues of imagination have been faded to a uniform, practical grey...",
            "In the ancient, rain-swept city of Lament, the past is not merely remembered; it is a physical, lingering presence..."
        ),
        arrayOf(
            "In the quiet, unassuming town of Newton's Crossing, young Mia is a dreamer obsessed with the hidden architecture of reality...",
            "In a world rebuilt by nature, where cities are grown from living wood and light is provided by glowing fungi...",
            "In the gleaming, brass-and-glass city of Alchemetria, the world is understood through the elegant language of chemistry..."
        ),
        arrayOf(
            "In the sprawling digital metropolis of Silicon Prime, where data flows like rivers and algorithms govern daily life...",
            "When the global internet suddenly collapses, taking down communications, financial systems, and basic infrastructure...",
            "In the year 2075, biotechnology has advanced to the point where human consciousness can be digitized and stored..."
        ),
        arrayOf(
            "When successful architect Elena returns to her small hometown to settle her grandmother's estate...",
            "In the glittering world of high-stakes fashion, where image is everything and relationships are often transactional...",
            "On a transatlantic cruise meant to be her honeymoon, Maya finds herself traveling alone..."
        ),
        arrayOf(
            "In the shadow of the rising Roman Empire, a young Celtic scribe named Brenna witnesses the systematic destruction...",
            "The year is 1914, and the world stands on the brink of a war unlike any witnessed before...",
            "In the bustling intellectual centers of 15th century Europe, a revolution is brewing..."
        ),
        arrayOf(
            "When renowned archaeologist Dr. Evangeline Sharp is found dead in her Cambridge study...",
            "The exclusive Olympus Club in 1920s London is a sanctuary for England's most powerful men...",
            "When software engineer Mark Rylan wakes up with no memory of the past 48 hours..."
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book)

        currentCategory = intent.getStringExtra("CATEGORY_NAME")
        if (currentCategory == null) {
            finish()
            return
        }

        setupCategoryTitle()
        setupBooksData()
        setupBackButton()
    }

    private fun setupCategoryTitle() {
        val tvCategoryTitle: TextView = findViewById(R.id.tvCategoryTitle)
        tvCategoryTitle.text = "$currentCategory Books"
    }

    private fun setupBackButton() {
        val btnBack: ImageButton = findViewById(R.id.btnBack)
        btnBack.setOnClickListener { finish() }
    }

    private fun setupBooksData() {
        when (currentCategory) {
            "Fiction" -> {
                setBookData(1, "The Great Adventure", "John Storyteller", R.drawable.b1, 0)
                setBookData(2, "Dreams of Tomorrow", "Sarah Writer", R.drawable.b2, 0)
                setBookData(3, "Echoes of the Past", "Michael Author", R.drawable.b3, 0)
            }
            "Science" -> {
                setBookData(1, "Quantum Universe", "Dr. Alan Physicist", R.drawable.b4, 1)
                setBookData(2, "Biology Wonders", "Dr. Maria Biologist", R.drawable.b5, 1)
                setBookData(3, "Chemistry in Life", "Dr. Robert Chemist", R.drawable.b6, 1)
            }
            "Technology" -> {
                setBookData(1, "Android Development", "Tech Expert", R.drawable.b7, 2)
                setBookData(2, "AI Revolution", "AI Specialist", R.drawable.b8, 2)
                setBookData(3, "Web Development", "Web Master", R.drawable.b9, 2)
            }
            "Romance" -> {
                setBookData(1, "Eternal Love", "Romance Writer", R.drawable.b10, 3)
                setBookData(2, "Hearts Entwined", "Love Author", R.drawable.b11, 3)
                setBookData(3, "Summer Romance", "Beach Writer", R.drawable.b12, 3)
            }
            "History" -> {
                setBookData(1, "Ancient Civilizations", "History Professor", R.drawable.b1, 4)
                setBookData(2, "World Wars", "Military Historian", R.drawable.b2, 4)
                setBookData(3, "Medieval Times", "Medieval Expert", R.drawable.b3, 4)
            }
            "Mystery" -> {
                setBookData(1, "The Silent Witness", "Mystery Author", R.drawable.b4, 5)
                setBookData(2, "Midnight Murder", "Thriller Writer", R.drawable.b5, 5)
                setBookData(3, "Hidden Clues", "Puzzle Master", R.drawable.b6, 5)
            }
        }
    }

    private fun setBookData(
        bookNumber: Int,
        title: String,
        author: String,
        imageRes: Int,
        categoryIndex: Int
    ) {
        try {
            val titleId = resources.getIdentifier("tvBook${bookNumber}Title", "id", packageName)
            findViewById<TextView>(titleId)?.text = title

            val authorId = resources.getIdentifier("tvBook${bookNumber}Author", "id", packageName)
            findViewById<TextView>(authorId)?.text = "by $author"

            val imgId = resources.getIdentifier("imgBook$bookNumber", "id", packageName)
            findViewById<ImageView>(imgId)?.setImageResource(imageRes)

            val descId =
                resources.getIdentifier("tvBook${bookNumber}Description", "id", packageName)
            val tvDescription = findViewById<TextView>(descId)

            if (tvDescription != null &&
                categoryIndex in longDescriptions.indices &&
                bookNumber - 1 in longDescriptions[categoryIndex].indices
            ) {
                setupReadMoreFunctionality(
                    tvDescription,
                    longDescriptions[categoryIndex][bookNumber - 1]
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setupReadMoreFunctionality(textView: TextView, fullText: String) {
        val paragraphs = fullText.split("\n\n")

        if (paragraphs.isNotEmpty()) {
            var preview = paragraphs[0]

            if (preview.length > 200) {
                preview = preview.substring(0, 200)
                val lastDot = preview.lastIndexOf('.')
                if (lastDot != -1) preview = preview.substring(0, lastDot + 1)
            }

            val displayText = "$preview... "
            val spannable = SpannableString("$displayText Read More")

            val clickableSpan = object : ClickableSpan() {
                override fun onClick(widget: View) {
                    textView.text = fullText
                    textView.movementMethod = null
                }
            }

            spannable.setSpan(
                clickableSpan,
                displayText.length,
                spannable.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            textView.text = spannable
            textView.movementMethod = LinkMovementMethod.getInstance()
        } else {
            textView.text = fullText
        }
    }
}
