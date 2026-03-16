package com.example.assign2

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MusicItem(
    val name: String, /**name: Name of the instrument.*/
    val imageResId: Int, /**imageResId: Resource ID of the instrument image*/
    val rating: Float, /**rating: Rating (from 0-5).*/
    val pricePerMonth: Int, /**pricePerMonth: Monthly rental price.*/
    val rentalDuration: Int = 1, /**rentalDuration: Number of rental weeks, default is 1.*/
    /**availableBrands: List of available brands for the instrument.*/
    val availableBrands: List<String> = listOf("YAMAHA", "ROLAND", "FENDER", "GIBSON"),
    val selectedBrand: String = "" /**selectedBrand: Brand selected by the user.*/
) : Parcelable
