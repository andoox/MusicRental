package com.example.assign2.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.assign2.MusicItem
import com.example.assign2.R
import com.google.android.material.snackbar.Snackbar

/**
 * BorrowedItemsAdapter is used to display a list of borrowed musical instruments in a RecyclerView.
 * It shows details such as instrument image, name, rating, monthly price, rental duration, and the selected brand.
 * It also provides a "Cancel Borrow" button for each item that allows the user to remove the borrowed item.
 *
 * @param borrowedItems A mutable list containing the borrowed MusicItem objects.
 * @param onItemClick A lambda function that is invoked when an item is clicked. In this case,
 *                    it can be left empty if no action is desired when clicking the item.
 */
class BorrowedItemsAdapter(
    private val borrowedItems: MutableList<MusicItem>,
    private val onItemClick: (MusicItem) -> Unit
) : RecyclerView.Adapter<BorrowedItemsAdapter.ViewHolder>() {

    /**
     * ViewHolder holds the views for each item in the RecyclerView.
     */
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // ImageView to display the instrument's image
        val imgInstrument: ImageView = itemView.findViewById(R.id.imgInstrument)
        // TextView to display the instrument's name
        val tvInstrumentName: TextView = itemView.findViewById(R.id.tvInstrumentName)
        // RatingBar to display the instrument's rating
        val ratingInstrument: RatingBar = itemView.findViewById(R.id.ratingInstrument)
        // TextView to display the price per month in credits
        val tvPricePerMonth: TextView = itemView.findViewById(R.id.tvPricePerMonth)
        // TextView to display the rental duration (number of weeks)
        val tvRentalDuration: TextView = itemView.findViewById(R.id.tvRentalDuration)
        // TextView to display the selected brand for the instrument
        val tvSelectedBrand: TextView = itemView.findViewById(R.id.tvSelectedBrand)
        // Button to cancel the borrow action for this item
        val btnCancelBorrow: Button = itemView.findViewById(R.id.btnCancelBorrow)
    }

    /**
     * onCreateViewHolder inflates the layout for each borrowed item.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Inflate the layout 'item_borrowed.xml' which represents a single borrowed item
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_borrowed, parent, false)
        return ViewHolder(view)
    }

    /**
     * onBindViewHolder binds the data to each view holder.
     * It sets the instrument's details and handles the cancel action.
     */
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        // Retrieve the borrowed item at the given position
        val item = borrowedItems[position]

        // Set the instrument name in the TextView
        holder.tvInstrumentName.text = item.name
        // Set the instrument image using its resource ID
        holder.imgInstrument.setImageResource(item.imageResId)
        // Set the instrument rating in the RatingBar
        holder.ratingInstrument.rating = item.rating
        // Set the monthly price using a string resource for formatting
        holder.tvPricePerMonth.text = holder.itemView.context.getString(
            R.string.price_per_month, item.pricePerMonth
        )
        // Display the rental duration in weeks. If more than one week, add an "s" at the end.
        holder.tvRentalDuration.text = "Duration: ${item.rentalDuration} week" + if (item.rentalDuration > 1) "s" else ""
        // Display the selected brand for this instrument
        holder.tvSelectedBrand.text = "Brand: ${item.selectedBrand}"

        // Handle the "Cancel Borrow" button click event.
        // When clicked, show a Snackbar to confirm cancellation and offer an UNDO action.
        holder.btnCancelBorrow.setOnClickListener {
            val pos = holder.adapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                // Display a Snackbar with an UNDO option.
                Snackbar.make(holder.itemView, "Cancelled borrow for ${item.name}", Snackbar.LENGTH_LONG)
                    .setAction("UNDO") {
                        // If UNDO is pressed, add the item back to the list and notify the adapter.
                        borrowedItems.add(pos, item)
                        notifyItemInserted(pos)
                    }
                    .show()
                // Remove the item from the list and notify the adapter.
                borrowedItems.removeAt(pos)
                notifyItemRemoved(pos)
            }
        }

        // Set an OnClickListener on the entire item view.
        // In this implementation, the onItemClick callback does nothing.
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    /**
     * Returns the total number of items in the borrowedItems list.
     */
    override fun getItemCount() = borrowedItems.size
}
