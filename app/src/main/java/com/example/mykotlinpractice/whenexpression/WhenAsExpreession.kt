package com.example.mykotlinpractice.whenexpression

fun main(){

    var animalName="Dog"

    var result = when(animalName){
        "Dog"-> "Animal is Dog"
        "Cat"->"Animal is Cat"
        else->"Animal not found"
    }

    println(result)

}