package data.api

import data.model.Layanan
import retrofit2.http.GET

interface ApiService {
    @GET("d80f7fb8e85514124e5e4b61f66d5cfc4a7d70c8/layanan.json")
    suspend fun getLayanan(): List<Layanan>
}