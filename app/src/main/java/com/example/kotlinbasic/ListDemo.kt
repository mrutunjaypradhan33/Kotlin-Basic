package com.example.kotlinbasic

fun  main(){
    // immutable list
    //val shoopingList= listOf("shart","pant","belt","glass","sonata watch")
    //mutable list
    val shoopingList=mutableListOf("shirt","pant","belt","sonata watch","gogles")
    shoopingList.add("Perfume")
    shoopingList.remove("sonata watch")
    shoopingList.add("Rolex watch")
    println(shoopingList)
    shoopingList.removeAt(3)
    println(shoopingList)
    shoopingList.add(2,"Tie")
    println(shoopingList)
    println(shoopingList[5])
    shoopingList[2]="shoes"
    println(shoopingList)
    shoopingList.set(0,"T-shirt")
    println(shoopingList)
    val isPresent= shoopingList.contains("shoes")
     if(isPresent){
         println("Yes shoes present")
     }else{
         println("shoes not present")
     }
    println(shoopingList.size)

   for(index in 0 .. shoopingList.size-1){
      println("The ${shoopingList[index]} Is in ${index} number")
//        if(item == "shoes") {
//            break
//        shoopingList.removeLast()
//      }
   }
}