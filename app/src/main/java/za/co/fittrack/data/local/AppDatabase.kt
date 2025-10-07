package za.co.fittrack.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import za.co.fittrack.data.model.ActivityEntity
import za.co.fittrack.data.model.NutritionEntity
import za.co.fittrack.data.model.User
import za.co.fittrack.data.model.Achievement

@Database(entities = [User::class, ActivityEntity::class, NutritionEntity::class, Achievement::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "fittrack.db").build().also { INSTANCE = it }
            }
    }
}
