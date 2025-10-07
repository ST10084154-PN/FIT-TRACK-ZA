package za.co.fittrack.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import za.co.fittrack.data.local.AppDao
import za.co.fittrack.data.local.AppDatabase
import za.co.fittrack.data.model.ActivityEntity
import za.co.fittrack.data.model.NutritionEntity
import za.co.fittrack.network.ApiClient
import za.co.fittrack.network.NetworkRepository
import kotlinx.coroutines.flow.Flow

class Repository private constructor(private val dao: AppDao, private val context: Context) {

    suspend fun addActivity(a: ActivityEntity) = withContext(Dispatchers.IO) { dao.insertActivity(a) }
    suspend fun addNutrition(n: NutritionEntity) = withContext(Dispatchers.IO) { dao.insertNutrition(n) }

    fun getActivitiesFlow(userId: String): Flow<List<ActivityEntity>> = dao.getActivities(userId)

    suspend fun syncPending() = withContext(Dispatchers.IO) {
        // Use NetworkRepository to post pending items to backend
        val netRepo = NetworkRepository(ApiClient.apiService, dao)
        netRepo.syncPendingActivities()
    }

    companion object {
        @Volatile private var INSTANCE: Repository? = null
        fun getInstance(context: Context): Repository {
            return INSTANCE ?: synchronized(this) {
                val db = AppDatabase.getInstance(context)
                Repository(db.appDao(), context).also { INSTANCE = it }
            }
        }
    }
}
