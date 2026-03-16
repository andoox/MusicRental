package com.example.assign2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.assign2.BorrowManager
import com.example.assign2.MusicItem
import com.example.assign2.R

/**
 * MusicAdapter is used to display a list of musical instruments in a RecyclerView.
 *
 * For each instrument, it shows the image, name, rating, and monthly price.
 * It also provides a "Borrow" button that allows the user to initiate the borrow action.
 *
 * @property instruments The list of musical instruments to display.
 * @property onBorrowClick A lambda function that is invoked when the "Borrow" button is clicked.
 */
class MusicAdapter(
    private val instruments: List<MusicItem>,
    private val onBorrowClick: (MusicItem) -> Unit
) : RecyclerView.Adapter<MusicAdapter.MusicViewHolder>() {

    /**
     * MusicViewHolder holds references to the views for each item.
     */
    class MusicViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // ImageView for displaying the instrument's image
        val imgInstrument: ImageView = itemView.findViewById(R.id.imgInstrument)
        // TextView for displaying the instrument's name
        val tvInstrumentName: TextView = itemView.findViewById(R.id.tvInstrumentName)
        // RatingBar to display the instrument's rating (from 0 to 5)
        val ratingInstrument: RatingBar = itemView.findViewById(R.id.ratingInstrument)
        // TextView to display the instrument's monthly rental price (in credits)
        val tvPricePerMonth: TextView = itemView.findViewById(R.id.tvPricePerMonth)
        // Button to allow the user to initiate the borrow action for the instrument
        val btnBorrow: Button = itemView.findViewById(R.id.btnBorrow)
    }

    /**
     * Called when RecyclerView needs a new ViewHolder of the given type.
     * This method inflates the item layout and returns a new ViewHolder.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MusicViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_music, parent, false)
        return MusicViewHolder(view)
    }

    /**
     * Called by RecyclerView to display the data at the specified position.
     * This method binds the data from a MusicItem to the views in the ViewHolder.
     */
    override fun onBindViewHolder(holder: MusicViewHolder, position: Int) {
        // Get the current instrument based on position
        val instrument = instruments[position]
        // Set the instrument name
        holder.tvInstrumentName.text = instrument.name
        // Set the instrument image using its resource ID
        holder.imgInstrument.setImageResource(instrument.imageResId)
        // Set the rating value in the RatingBar
        holder.ratingInstrument.rating = instrument.rating
        // Format and set the price per month (using a string resource)
        holder.tvPricePerMonth.text = holder.itemView.context.getString(
            R.string.price_per_month, instrument.pricePerMonth
        )

        // Check if this instrument has already been borrowed.
        // The BorrowManager holds the list of borrowed instruments.
        if (BorrowManager.borrowedItems.contains(instrument)) {
            // If the instrument is already borrowed, hide the "Borrow" button.
            // Alternatively, you could change its text to "Already Borrowed" if desired.
            holder.btnBorrow.visibility = View.GONE
        } else {
            // Otherwise, ensure the "Borrow" button is visible.
            holder.btnBorrow.visibility = View.VISIBLE
            // Set the click listener for the "Borrow" button
            holder.btnBorrow.setOnClickListener {
                // Double-check that the instrument is not already in the borrowed list
                if (!BorrowManager.borrowedItems.contains(instrument)) {
                    // Add the instrument to the borrowed items list
                    BorrowManager.borrowedItems.add(instrument)
                }
                // Invoke the provided onBorrowClick callback with the current instrument.
                onBorrowClick(instrument)
            }
        }
    }

    /**
     * Returns the total number of instruments in the list.
     */
    override fun getItemCount() = instruments.size
}
