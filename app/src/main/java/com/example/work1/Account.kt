package com.example.work1

open class Account(
    val accountNumber: String,
    var ownerName: String)

    {
    private var balance: Double = 0.0
    fun getBalance(): Double {
        return balance
    }

    fun deposit (amount: Double) {
        if (amount > 0) {
            balance += amount
            println("Deposit Complete: $amount GEL ")
        } else{
            println("Deposit failed due to an invalid amount")
        }
    }

    open fun withdraw(amount: Double) {
        if (amount> 0 && balance>= amount)
        {
            balance -= amount
            println("Withdrawal: $amount GEL")
        } else
        {
            println("Operation could not be performed, Check the balance")
        }
    }
    fun printInfo() {
        println("Owner: $ownerName")
        println("Account Number: $accountNumber")
        println("Balance: $balance GEL")
    }


}
