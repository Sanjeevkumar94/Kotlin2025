package com.example.mykotlinpractice.whenexpression

fun main(){


    var animalName = "Cat"

    when(animalName){
        "Dog"-> println("Animal is Dog")
        "Cat"-> println("Animal is Cat")
        else -> println("Animal not found")
    }




}