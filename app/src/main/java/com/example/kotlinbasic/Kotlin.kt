package com.example.kotlinbasic

fun main(){
    println("Please enter a number")
    var inputString = readln()
    var inputNumber = inputString.toInt()
    val multpliar =5

    println("Result of operation is:" + multpliar * inputNumber)
}