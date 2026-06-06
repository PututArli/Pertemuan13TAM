package data.model

import com.google.gson.annotations.SerializedName

data class Layanan(
    val nama:  String,
    val deskripsi: String,
    val harga: Int,
    @SerializedName("image_url") val imageUrl: String
)
