package com.example.kotlinbasic
class Dog(val name: String, val breed: String, var age: Int)  {


    init {
        brak(name ?: "")
    }

    fun brak(name: String){
        println("$name Bhoo Bhoo !!!")
    }
}