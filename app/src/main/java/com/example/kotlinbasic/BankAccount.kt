package com.example.kotlinbasic

class BankAccount(val accountHolderName: String, var accountBalance: Double ) {
   private  val TransactionHistory = mutableListOf<String>()

    fun diposit(amount: Double){
        accountBalance +=amount
        TransactionHistory.add("$accountHolderName is Diposit $amount")
        TransactionHistory.add("Account Balance = $accountBalance")
    }
    fun withdraw(amount: Double){
        if(accountBalance >= amount){
            accountBalance -= amount
            TransactionHistory.add("$accountHolderName is Withdraw $amount")
            TransactionHistory.add("Account Balance = $accountBalance")
        }else{
            TransactionHistory.add("You don't have Balance $amount")
            TransactionHistory.add("Account Balance = $accountBalance")
        }
    }
     fun displayTransactionHistory(){
         println("Transaction History for $accountHolderName")
         for(transaction in TransactionHistory){
           println(transaction)
          }
     }
}