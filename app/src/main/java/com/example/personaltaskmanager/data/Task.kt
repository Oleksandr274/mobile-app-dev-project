package com.example.personaltaskmanager.data
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val priority: Long = 0, // 0:low, 1:medium, 2:high
    val isCompleted: Boolean = false,
    val createdAt: Long = Date().time
){
    fun getPriorityColor(): Long {
        return when(priority) {
            2L -> 0xFFFF5252 // red for high
            1L -> 0xFFFFB74D // orange for medium
            else -> 0xFF4CAF50 //green for low
        }
    }

    fun getPriorityText(): String {
        return when (priority) {
            2L -> "High"
            1L -> "Medium"
            else -> "Low"
        }
    }


}
