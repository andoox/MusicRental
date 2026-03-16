package com.example.assign2

/**
 * DataProvider provides sample data for the instrument list.
 * This data is stored in memory (not saved to disk).
 */

object DataProvider {
    fun getMusicItems(): List<MusicItem> {
        return listOf(
            MusicItem("Guitar", R.drawable.guitar, 4.5f, 50),
            MusicItem("Violin", R.drawable.violin, 4.5f, 60),
            MusicItem("Piano", R.drawable.piano, 5.0f, 100),
            MusicItem("Drum", R.drawable.drum, 4.0f, 150),
            MusicItem("Saxophone", R.drawable.saxophone, 4.0f, 80),
            MusicItem("Trumpet", R.drawable.trumpet, 4.5f, 80)

        )
    }
}
