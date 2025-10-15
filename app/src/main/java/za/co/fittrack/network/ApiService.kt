package za.co.fittrack.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import za.co.fittrack.data.model.ActivityEntity

interface ApiService {
    @GET("activities")
    suspend fun getActivities(): Response<List<ActivityEntity>>

    @POST("activity")
    suspend fun postActivity(@Body activity: ActivityEntity): Response<Map<String, Any>>
}
