package com.example.assign2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.assign2.R
import com.google.android.material.slider.Slider

/**
 * BorrowActivity displays the details of the selected musical instrument.
 * The user can select the rental duration using a Slider and choose a brand using a RadioGroup.
 * Before confirming the borrowing, the activity checks:
 *  - That the user has selected a brand.
 *  - That the product with the same name and selected brand hasn't been borrowed already.
 * If the checks pass, a copy of the MusicItem is created with updated rentalDuration and selectedBrand,
 * and then added to the BorrowManager.
 */
class BorrowActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_borrow)

        // Map views from the layout (activity_borrow.xml)
        val imgInstrument: ImageView = findViewById(R.id.imgInstrument)
        val tvInstrumentName: TextView = findViewById(R.id.tvInstrumentName)
        val ratingInstrument: RatingBar = findViewById(R.id.ratingInstrument)
        val tvPricePerMonth: TextView = findViewById(R.id.tvPricePerMonth)
        val rgBrands: RadioGroup = findViewById(R.id.rgBrands)
        val sliderWeeks: Slider = findViewById(R.id.sliderWeeks)
        val tvSelectedWeeks: TextView = findViewById(R.id.tvSelectedWeeks)
        val btnConfirm: Button = findViewById(R.id.btnConfirm)
        val btnCancel: Button = findViewById(R.id.btnCancel)

        // Retrieve the MusicItem object passed via Intent
        val instrument: MusicItem? = intent.getParcelableExtra("music_item")

        // Display the instrument's information if available
        instrument?.let { inst ->
            tvInstrumentName.text = inst.name
            imgInstrument.setImageResource(inst.imageResId)
            ratingInstrument.rating = inst.rating
            tvPricePerMonth.text = getString(R.string.price_per_month, inst.pricePerMonth)

            // Populate the RadioGroup with available brands from the MusicItem
            rgBrands.removeAllViews() // Clear any existing views in the RadioGroup
            for (brand in inst.availableBrands) {
                // Create a new RadioButton for each brand option
                val rb = RadioButton(this)
                rb.text = brand
                // Generate a unique ID for the RadioButton
                rb.id = RadioButton.generateViewId()
                // Add the RadioButton to the RadioGroup
                rgBrands.addView(rb)
            }
            // Do NOT set any default selection; force the user to choose explicitly
        }

        // Listen for changes on the slider to update the rental duration display
        sliderWeeks.addOnChangeListener { _, value, _ ->
            val weeks = value.toInt()
            tvSelectedWeeks.text = "Rental Duration: $weeks week" + if (weeks > 1) "s" else ""
        }

        // Set up the Confirm button click event
        btnConfirm.setOnClickListener {
            val selectedWeeks = sliderWeeks.value.toInt()

            // Check if the user has selected a brand; if not, prompt the user
            val checkedId = rgBrands.checkedRadioButtonId
            if (checkedId == -1) {
                Toast.makeText(this, "Please select a brand", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            // Retrieve the selected brand from the RadioButton
            val selectedBrand = findViewById<RadioButton>(checkedId).text.toString()

            instrument?.let { inst ->
                // Check for duplicates: if an item with the same name and selected brand is already borrowed
                val alreadyBorrowed = BorrowManager.borrowedItems.any {
                    it.name == inst.name && it.selectedBrand == selectedBrand
                }
                if (alreadyBorrowed) {
                    Toast.makeText(this, "Product already borrowed with this brand", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                // Create a copy of the MusicItem with the updated rental duration and selected brand
                val updatedInstrument = inst.copy(rentalDuration = selectedWeeks, selectedBrand = selectedBrand)
                // Remove any previous instance of this product (if any) to avoid duplication
                BorrowManager.borrowedItems.removeAll { it.name == updatedInstrument.name }
                // Add the updated instrument to the borrowed items list
                BorrowManager.borrowedItems.add(updatedInstrument)
                // Show a confirmation message to the user
                Toast.makeText(
                    this,
                    "You borrowed ${inst.name} for $selectedWeeks week(s) with brand $selectedBrand",
                    Toast.LENGTH_SHORT
                ).show()
            }
            // End the activity and return to the previous screen
            finish()
        }

        // Set up the Cancel button click event to simply close the activity without saving
        btnCancel.setOnClickListener {
            finish()
        }
    }
}
