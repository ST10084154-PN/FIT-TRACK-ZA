package za.co.fittrack.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import za.co.fittrack.data.model.ActivityEntity
import za.co.fittrack.data.model.NutritionEntity
import za.co.fittrack.data.model.User
import za.co.fittrack.data.model.Achievement

@Dao
interface AppDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivity(a: ActivityEntity)

    @Query("SELECT * FROM activities WHERE userId = :userId ORDER BY timestamp DESC")
    fun getActivities(userId: String): Flow<List<ActivityEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNutrition(n: NutritionEntity)

    @Query("SELECT * FROM nutrition WHERE userId = :userId ORDER BY timestamp DESC")
    fun getNutrition(userId: String): Flow<List<NutritionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getUser(id: String): User?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievement(a: Achievement)

    @Query("SELECT * FROM achievements WHERE userId = :userId")
    fun getAchievements(userId: String): Flow<List<Achievement>>

    @Query("SELECT * FROM activities WHERE synced = 0")
    suspend fun getPendingActivities(): List<ActivityEntity>

    @Query("SELECT * FROM nutrition WHERE synced = 0")
    suspend fun getPendingNutrition(): List<NutritionEntity>

    @Update
    suspend fun updateActivity(a: ActivityEntity)

    @Update
    suspend fun updateNutrition(n: NutritionEntity)
}
