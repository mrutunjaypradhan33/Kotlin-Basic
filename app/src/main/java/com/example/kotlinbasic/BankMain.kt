package com.example.kotlinbasic

fun main() {
    val sbi=BankAccount("Siba Pradhan",0.0)
    sbi.diposit(5000.0)
    sbi.withdraw(200.0)
    sbi.withdraw(1000.0)
    sbi.withdraw(800.0)
    sbi.withdraw(1000.0)
    sbi.withdraw(3000.0)
    sbi.displayTransactionHistory()
}

