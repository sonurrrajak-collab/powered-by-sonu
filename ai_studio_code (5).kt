package com.rahul.expensemanager.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.rahul.expensemanager.data.DateUtils
import com.rahul.expensemanager.data.ExpenseDatabase
import com.rahul.expensemanager.data.ExpenseEntity
import com.rahul.expensemanager.data.MoneyUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

val DEFAULT_CATEGORIES = listOf(
    "Grocery",
    "Milk & Dairy",
    "Vegetables",
    "Fruits",
    "Petrol",
    "Diesel",
    "Transportation",
    "Electricity Bill",
    "Water Bill",
    "Mobile Recharge",
    "Internet Bill",
    "House Rent",
    "Medical & Healthcare",
    "Shopping",
    "Food & Restaurant",
    "Education",
    "Entertainment",
    "Travel",
    "Personal Care",
    "Other Expenses"
)

data class ExpenseFormState(
    val amountInput: String = "",
    val date: String = DateUtils.todayKey(),
    val category: String = DEFAULT_CATEGORIES.first(),
    val notes: String = "",
    val amountError: String? = null,
    val message: String? = null
)

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = ExpenseDatabase.getInstance(application).expenseDao()

    val expenses: StateFlow<List<ExpenseEntity>> = dao.getAllExpenses()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val totalPaise: StateFlow<Long> = dao.getTotalPaise()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0L
        )

    private val _formState = MutableStateFlow(ExpenseFormState())
    val formState: StateFlow<ExpenseFormState> = _formState.asStateFlow()

    fun onAmountChange(value: String) {
        _formState.update { it.copy(amountInput = value, amountError = null, message = null) }
    }

    fun onDateChange(dateKey: String) {
        _formState.update { it.copy(date = dateKey, message = null) }
    }

    fun onCategoryChange(category: String) {
        _formState.update { it.copy(category = category, message = null) }
    }

    fun onNotesChange(notes: String) {
        _formState.update { it.copy(notes = notes, message = null) }
    }

    fun clearMessage() {
        _formState.update { it.copy(message = null) }
    }

    fun saveExpense() {
        val current = _formState.value
        val paise = MoneyUtils.parseAmountToPaise(current.amountInput)
        if (paise == null) {
            _formState.update {
                it.copy(amountError = "Enter a valid amount greater than 0 (max 2 decimals)")
            }
            return
        }

        viewModelScope.launch {
            dao.insertExpense(
                ExpenseEntity(
                    amountPaise = paise,
                    date = current.date,
                    category = current.category,
                    notes = current.notes.trim()
                )
            )
            _formState.update {
                ExpenseFormState(
                    date = current.date,
                    category = current.category,
                    message = "Expense saved!"
                )
            }
        }
    }

    fun deleteExpense(expense: ExpenseEntity) {
        viewModelScope.launch {
            dao.deleteExpense(expense)
            _formState.update { it.copy(message = "Expense deleted") }
        }
    }
}