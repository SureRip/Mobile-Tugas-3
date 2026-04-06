package com.example.mobiletugas3

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UserData(
    val nama: String,
    val nim: String,
    val prodi: String,
    val jenisKelamin: String,
    val hobi: String
) : Parcelable