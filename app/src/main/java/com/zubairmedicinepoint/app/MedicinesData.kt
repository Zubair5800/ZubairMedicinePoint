package com.zubairmedicinepoint.app

data class MedicineItem(
    val id: Int,
    val name: String,
    val price: Double,
    val stock: Int
)

object MedicinesData {
    val sampleList = listOf(
        MedicineItem(1, "Panadol 500mg", 35.0, 50),
        MedicineItem(2, "Augmentin 625mg", 480.0, 20)
    )
}
