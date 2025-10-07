package za.co.fittrack.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: String,
    val email: String,
    val biometricsEnabled: Boolean = false
)

@Entity(tableName = "activities")
data class ActivityEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val type: String,
    val durationMinutes: Int,
    val calories: Int,
    val timestamp: Long,
    val synced: Boolean = false
)

@Entity(tableName = "nutrition")
data class NutritionEntity(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val userId: String,
    val foodItem: String,
    val calories: Int,
    val timestamp: Long,
    val synced: Boolean = false
)

@Entity(tableName = "achievements")
data class Achievement(
    @PrimaryKey val id: String,
    val userId: String,
    val badgeName: String,
    val achievedAt: Long
)
