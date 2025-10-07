package za.co.fittrack.network

import retrofit2.HttpException
import za.co.fittrack.data.local.AppDao
import za.co.fittrack.data.model.ActivityEntity
import java.io.IOException

class NetworkRepository(private val api: ApiService, private val dao: AppDao) {
    suspend fun syncPendingActivities(): Result<Unit> {
        try {
            val pending = dao.getPendingActivities()
            pending.forEach { a ->
                val res = api.postActivity(a)
                if (res.isSuccessful) {
                    dao.updateActivity(a.copy(synced = true))
                } else {
                    // keep unsynced
                }
            }
            return Result.success(Unit)
        } catch (e: IOException) {
            return Result.failure(e)
        } catch (e: HttpException) {
            return Result.failure(e)
        }
    }
}
