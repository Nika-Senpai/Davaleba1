package com.example.work1

class VIPAccount(accountNumber: String, ownerName: String,
    private val transactionFee: Double = 2.0) : Account(accountNumber, ownerName) {

    override fun withdraw(amount: Double) {
        val totalAmount = amount + transactionFee
        if (getBalance() >= totalAmount)
        {
            println("VIP account withdrawal: Amount $amount GEL plus Commission $transactionFee GEL")
            super.withdraw(totalAmount)
        }
        else
        {
            println("Operation failed due to insufficient funds on VIP Account")
        }
    }

}



