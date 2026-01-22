package com.example.explicitintentparceable

import kotlinx.parcelize.Parcelize
import android.os.Parcelable

@Parcelize
data class Mahasiswa(
    val nama: String,
    val nim: String,
    val prodi: String
) : Parcelable