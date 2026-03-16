package com.example.assign2

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.assign2.adapter.BorrowedItemsAdapter

/**
 * BorrowedItemsActivity displays the list of borrowed musical instruments.
 * The activity shows the borrowed items in a RecyclerView and provides a button
 * to return to the MainActivity.
 *
 * Note: The onItemClick callback for the adapter is provided but does nothing.
 *       This prevents navigation to another activity when clicking on an item.
 */
class BorrowedItemsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Set the content view using the corresponding layout file
        setContentView(R.layout.activity_borrowed_items)

        // Retrieve the list of borrowed items from the BorrowManager (data kept in memory)
        val borrowedItems = BorrowManager.borrowedItems

        // Find the RecyclerView defined in the activity_borrowed_items.xml layout
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewBorrowed)
        // Set a LinearLayoutManager to display items in a vertical list
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Set the adapter for the RecyclerView.
        // The BorrowedItemsAdapter takes the list of borrowed items and a callback for item clicks.
        // In this case, the callback does nothing, preventing navigation on item click.
        recyclerView.adapter = BorrowedItemsAdapter(borrowedItems) { item ->
            // No action is taken when an item is clicked.
            // Optionally, you could display item details if desired.
        }

        // Find the "Back to Main" button and set its click listener to finish this activity,
        // returning the user to MainActivity.
        findViewById<Button>(R.id.btnBackToMain).setOnClickListener {
            finish()
        }
    }
}
