package com.example.kotlinbasic
data class coffeeFor(val name: String, val sugar: Int, val size: String, val cream: Int)
fun main() {
    val coffeeForShiva = coffeeFor("shiva", 5, "l", 4)
    coffeMachin(coffeeForShiva)
}
fun coffeMachin(coffeeFor : coffeeFor ){
    if(coffeeFor.sugar == 1){
        println("coffee with ${coffeeFor.sugar} spoon of sugar for ${coffeeFor.name} with size ${coffeeFor.size} and with crime ${coffeeFor.cream}")
    }else if(coffeeFor.sugar == 0){
        println("coffee with no sugar for ${coffeeFor.name}")
    }else
        println("coffee with ${coffeeFor.sugar} spoon of sugar for ${coffeeFor.name} with size ${coffeeFor.size} and with crime ${coffeeFor.cream}")
}