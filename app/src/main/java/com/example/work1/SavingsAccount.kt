package com.example.work1

class SavingsAccount(accountNumber: String, ownerName: String) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double)
    {
        if (amount > 500) {
            println("Error: Amount must be equal or lower than 500 GEL")
            return
        }
        super.withdraw(amount)
    }
}