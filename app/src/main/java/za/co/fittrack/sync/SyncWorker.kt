package za.co.fittrack.sync

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import za.co.fittrack.data.Repository
import android.util.Log

class SyncWorker(appContext: Context, params: WorkerParameters) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        val repo = Repository.getInstance(applicationContext)
        return try {
            repo.syncPending()
            Log.d("SyncWorker","Sync completed")
            Result.success()
        } catch (e: Exception) {
            Log.e("SyncWorker","Sync failed: ${e.message}")
            Result.retry()
        }
    }
}
