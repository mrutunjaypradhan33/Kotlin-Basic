package com.example.kotlinbasic

fun main(){

    var computerChose= ""
    var userChose=""

    println("Rock, Paper or Scissor")
    userChose= readln()

val rendomNumber= (1..3).random()

    when (rendomNumber) {
        1 -> {
            computerChose= "Rock";
        }
        2 -> {
            computerChose ="Paper"
        }
        3 -> {
            computerChose="Scissor"
        }
    }
     println(computerChose)


    val winner= when{
        userChose == computerChose -> "Tie"
        userChose == "Rock" && computerChose == "scissor" -> "Player"
        userChose == "Paper" && computerChose == "Rock" -> "Player"
        userChose == "Scissor" && computerChose == "Paper" -> "Player"
        else -> "Comptur"
    }
       if(winner == "Tie"){
           println("It is Tie")
       }else{
           println(winner +" won!")
       }
}