package com.example.assign2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * MainActivity displays the list of musical instruments in a "one-at-a-time" view.
 * It shows a single instrument's details (image, name, rating, and monthly price) at a time,
 * and provides "Next" and "Previous" buttons to navigate through the available instruments.
 * There is also a "Borrow" button to open the BorrowActivity for the currently displayed instrument,
 * and a "View Borrowed Items" button to view the list of instruments that have been borrowed.
 */
class MainActivity : AppCompatActivity() {

    // List of instruments provided by the DataProvider
    private lateinit var instruments: List<MusicItem>
    // Index of the currently displayed instrument
    private var currentIndex = 0

    // UI components for displaying instrument details
    private lateinit var imgInstrument: ImageView
    private lateinit var tvInstrumentName: TextView
    private lateinit var ratingInstrument: RatingBar
    private lateinit var tvPricePerMonth: TextView

    // Navigation and action buttons
    private lateinit var btnBorrow: Button
    private lateinit var btnNext: Button
    private lateinit var btnPrevious: Button
    private lateinit var btnViewBorrowed: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set the activity layout from activity_main.xml
        setContentView(R.layout.activity_main)

        // Map views from the layout file
        imgInstrument = findViewById(R.id.imgInstrument)
        tvInstrumentName = findViewById(R.id.tvInstrumentName)
        ratingInstrument = findViewById(R.id.ratingInstrument)
        tvPricePerMonth = findViewById(R.id.tvPricePerMonth)
        btnBorrow = findViewById(R.id.btnBorrow)
        btnNext = findViewById(R.id.btnNext)
        btnPrevious = findViewById(R.id.btnPrevious)
        btnViewBorrowed = findViewById(R.id.btnViewBorrowed)

        // Retrieve the list of instruments from the DataProvider
        instruments = DataProvider.getMusicItems()

        // Display the first instrument in the list
        updateUI()

        // Set up the "Next" button to advance to the next instrument.
        // If the current instrument is the last one, wrap around to the first instrument.
        btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % instruments.size
            updateUI()
        }

        // Set up the "Previous" button to go back to the previous instrument.
        // If the current instrument is the first one, wrap around to the last instrument.
        btnPrevious.setOnClickListener {
            currentIndex = if (currentIndex - 1 < 0) instruments.size - 1 else currentIndex - 1
            updateUI()
        }

        // Set up the "Borrow" button to start BorrowActivity.
        // Pass the currently displayed MusicItem as a Parcelable extra in the Intent.
        btnBorrow.setOnClickListener {
            val instrument = instruments[currentIndex]
            val intent = Intent(this, BorrowActivity::class.java).apply {
                putExtra("music_item", instrument)
            }
            startActivity(intent)
        }

        // Set up the "View Borrowed Items" button to open BorrowedItemsActivity,
        // where the user can view the list of borrowed instruments.
        btnViewBorrowed.setOnClickListener {
            startActivity(Intent(this, BorrowedItemsActivity::class.java))
        }
    }

    /**
     * Updates the UI with the details of the current instrument based on currentIndex.
     */
    private fun updateUI() {
        val instrument = instruments[currentIndex]
        // Update the TextView to show the instrument's name
        tvInstrumentName.text = instrument.name
        // Set the instrument's image using its resource ID
        imgInstrument.setImageResource(instrument.imageResId)
        // Set the RatingBar value to the instrument's rating
        ratingInstrument.rating = instrument.rating
        // Update the price TextView with formatted text
        tvPricePerMonth.text = getString(R.string.price_per_month, instrument.pricePerMonth)
    }
}
