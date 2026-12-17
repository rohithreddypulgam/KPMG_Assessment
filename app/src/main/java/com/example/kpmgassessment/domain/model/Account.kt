package com.example.kpmgassessment.domain.model

import java.util.Locale

enum class AccountType(val displayName: String) {
    CURRENT("Current Account"),
    SAVINGS("Savings Account"),
    CREDIT_CARD("Credit Card")
}

data class Account(
    val id: String,
    val accountType: AccountType,
    val maskedAccountNumber: String,
    val balance: Double,
    val currencySymbol: String = "£",
    val transactions: List<Transaction> = emptyList()
) {
    val formattedBalance: String
        get() = String.format(Locale.UK, "%s%,.2f", currencySymbol, balance)
}
