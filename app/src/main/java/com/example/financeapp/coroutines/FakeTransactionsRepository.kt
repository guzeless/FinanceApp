package com.example.financeapp.coroutines

import com.example.financeapp.Transaction
import com.example.financeapp.TransactionType
import kotlinx.coroutines.delay
import java.io.IOException

private const val LOAD_DELAY_MS = 1_200L

internal class FakeTransactionsRepository {
    suspend fun load(shouldFail: Boolean): List<Transaction> {
        delay(LOAD_DELAY_MS)
        if (shouldFail) throw IOException("Не удалось получить список операций")

        return listOf(
            Transaction(amount = 320, type = TransactionType.EXPENSE, description = "Обед"),
            Transaction(amount = 1_200, type = TransactionType.INCOME, description = "Фриланс"),
        )
    }
}
