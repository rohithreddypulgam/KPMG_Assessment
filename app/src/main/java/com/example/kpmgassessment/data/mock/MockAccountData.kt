package com.example.kpmgassessment.data.mock

import com.example.kpmgassessment.domain.model.Account
import com.example.kpmgassessment.domain.model.AccountType
import com.example.kpmgassessment.domain.model.Transaction

object MockAccountData {
    fun getAccounts(): List<Account> {
        return listOf(
            Account(
                id = "acc_001",
                accountType = AccountType.CURRENT,
                maskedAccountNumber = "**** 1234",
                balance = 5250.00,
                currencySymbol = "₹",
                transactions = listOf(
                    Transaction("tx_01", "Supermarket", "Groceries", 45.80, "Today, 14:30", isDebit = true),
                    Transaction("tx_02", "Salary", "Income", 2850.00, "Yesterday, 09:00", isDebit = false),
                    Transaction("tx_03", "Coffee", "Food & Drink", 4.25, "24 Oct 2024", isDebit = true),
                    Transaction("tx_04", "Transport", "Travel", 12.50, "23 Oct 2024", isDebit = true)
                )
            ),
            Account(
                id = "acc_002",
                accountType = AccountType.SAVINGS,
                maskedAccountNumber = "**** 5678",
                balance = 12750.00,
                currencySymbol = "₹",
                transactions = listOf(
                    Transaction("tx_05", "Savings", "Transfer", 500.00, "01 Oct 2024", isDebit = false),
                    Transaction("tx_06", "Interest Paid", "Interest", 32.40, "30 Sep 2024", isDebit = false)
                )
            ),
            Account(
                id = "acc_003",
                accountType = AccountType.CREDIT_CARD,
                maskedAccountNumber = "**** 9012",
                balance = 1200.00,
                currencySymbol = "₹",
                transactions = listOf(
                    Transaction("tx_07", "Amazon", "Shopping", 149.99, "22 Oct 2024", isDebit = true),
                    Transaction("tx_08", "Gas", "Bills", 85.50, "18 Oct 2024", isDebit = true)
                )
            )
        )
    }
}
