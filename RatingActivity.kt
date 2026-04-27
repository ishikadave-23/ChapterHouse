package com.example.pro

import android.content.SharedPreferences
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.pro.R

class RatingActivity : AppCompatActivity() {

    private lateinit var ratingBar: RatingBar
    private lateinit var etFeedback: EditText
    private lateinit var btnSubmit: Button
    private lateinit var tvBookTitle: TextView
    private lateinit var tvRatingDisplay: TextView
    private lateinit var tvRatingStars: TextView
    private lateinit var tvCharCount: TextView
    private lateinit var tvFinalRating: TextView
    private lateinit var tvFinalFeedback: TextView
    private lateinit var cardRatingSummary: CardView
    private lateinit var btnBack: ImageButton

    private val PREFS_NAME = "BookRatingsPrefs"
    private val KEY_RATING = "submitted_rating"
    private val KEY_FEEDBACK = "submitted_feedback"
    private val KEY_IS_SUBMITTED = "is_submitted"
    private var currentBookTitle: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rating)

        initializeViews()
        setupBookTitle()
        loadSavedRating()
        setupRatingBar()
        setupFeedbackEditText()
        setupSubmitButton()
        setupBackButton()
    }

    private fun initializeViews() {
        ratingBar = findViewById(R.id.ratingBar)
        etFeedback = findViewById(R.id.etFeedback)
        btnSubmit = findViewById(R.id.btnSubmit)
        tvBookTitle = findViewById(R.id.tvBookTitle)
        tvRatingDisplay = findViewById(R.id.tvRatingDisplay)
        tvRatingStars = findViewById(R.id.tvRatingStars)
        tvCharCount = findViewById(R.id.tvCharCount)
        tvFinalRating = findViewById(R.id.tvFinalRating)
        tvFinalFeedback = findViewById(R.id.tvFinalFeedback)
        cardRatingSummary = findViewById(R.id.cardRatingSummary)
        btnBack = findViewById(R.id.btnBack)
    }

    private fun setupBookTitle() {
        currentBookTitle = intent.getStringExtra("BOOK_TITLE")
        tvBookTitle.text = currentBookTitle?.let { "Rate \"$it\"" }
    }

    private fun loadSavedRating() {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        val isSubmitted = prefs.getBoolean(KEY_IS_SUBMITTED, false)

        if (isSubmitted) {
            val savedRating = prefs.getFloat(KEY_RATING, 0f)
            val savedFeedback = prefs.getString(KEY_FEEDBACK, "") ?: ""
            showRatingSummary(savedRating, savedFeedback, false)
        }
    }

    private fun setupRatingBar() {
        ratingBar.setOnRatingBarChangeListener { _, rating, _ ->
            updateRatingDisplay(rating)
        }
    }

    private fun setupFeedbackEditText() {
        etFeedback.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateCharacterCount(s?.length ?: 0)
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupSubmitButton() {
        btnSubmit.setOnClickListener { submitRating() }
    }

    private fun setupBackButton() {
        btnBack.setOnClickListener {
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }
    }

    private fun updateRatingDisplay(rating: Float) {
        tvRatingDisplay.text = String.format("%.1f", rating)
        val stars = getStarString(rating)
        tvRatingStars.text = stars
        val color = getRatingColor(rating)
        tvRatingDisplay.setTextColor(color)
        tvRatingStars.setTextColor(color)
    }

    private fun getStarString(rating: Float): String {
        val fullStars = rating.toInt()
        val halfStar = (rating - fullStars) >= 0.5f
        val stars = StringBuilder()

        repeat(fullStars) { stars.append("★") }
        if (halfStar) stars.append("½")
        while (stars.length < 5) stars.append("☆")

        return stars.toString()
    }

    private fun getRatingColor(rating: Float): Int {
        return when {
            rating >= 4 -> getColor(R.color.rating_high)
            rating >= 3 -> getColor(R.color.rating_medium)
            rating >= 2 -> getColor(R.color.rating_low)
            else -> getColor(R.color.rating_very_low)
        }
    }

    private fun updateCharacterCount(count: Int) {
        tvCharCount.text = "$count/500"
        tvCharCount.setTextColor(
            if (count > 500) getColor(android.R.color.holo_red_dark)
            else getColor(android.R.color.darker_gray)
        )
    }

    private fun submitRating() {
        val rating = ratingBar.rating
        val feedback = etFeedback.text.toString().trim()

        if (rating == 0f) {
            Toast.makeText(this, "Please give a rating!", Toast.LENGTH_SHORT).show()
            ratingBar.requestFocus()
            return
        }

        if (feedback.length > 500) {
            Toast.makeText(this, "Feedback too long! Maximum 500 characters.", Toast.LENGTH_SHORT).show()
            return
        }

        saveRatingToStorage(rating, feedback)
        showRatingSummary(rating, feedback, true)
        Toast.makeText(this, "Thank you for your $rating ★ rating!", Toast.LENGTH_LONG).show()
    }

    private fun showRatingSummary(rating: Float, feedback: String, showAnimation: Boolean) {
        tvFinalRating.text = "You rated: $rating ★"
        tvFinalFeedback.text = if (feedback.isEmpty()) "No feedback provided" else "Feedback: \"$feedback\""
        cardRatingSummary.visibility = View.VISIBLE

        if (showAnimation) {
            etFeedback.setText("")
            ratingBar.rating = 0f
            updateCharacterCount(0)
        }

        cardRatingSummary.post { cardRatingSummary.requestFocus() }
    }

    private fun saveRatingToStorage(rating: Float, feedback: String) {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        with(prefs.edit()) {
            putFloat(KEY_RATING, rating)
            putString(KEY_FEEDBACK, feedback)
            putBoolean(KEY_IS_SUBMITTED, true)
            apply()
        }
    }

    // Optional: clear saved rating
    fun clearSavedRating() {
        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        with(prefs.edit()) {
            remove(KEY_RATING)
            remove(KEY_FEEDBACK)
            remove(KEY_IS_SUBMITTED)
            apply()
        }
        cardRatingSummary.visibility = View.GONE
        btnSubmit.visibility = View.VISIBLE
    }
}
