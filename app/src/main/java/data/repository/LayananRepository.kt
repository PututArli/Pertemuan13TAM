package data.repository
import data.model.Layanan
import data.api.ApiService
import data.api.RetrofitClient

class LayananRepository{
    suspend fun getLayanan(): List<Layanan> {
        return try {
            RetrofitClient.instance.getLayanan()
        } catch (e: Exception ){
            emptyList()
        }
    }
}
