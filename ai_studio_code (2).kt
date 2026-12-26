package com.rahul.expensemanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    /** Stored strictly as positive integer paise (₹1 = 100 paise) */
    val amountPaise: Long,
    /** Local calendar date in YYYY-MM-DD format */
    val date: String,
    val category: String,
    val notes: String,
    val createdAt: Long = System.currentTimeMillis()
)