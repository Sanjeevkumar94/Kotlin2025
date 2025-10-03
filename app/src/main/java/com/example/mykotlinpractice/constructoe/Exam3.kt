package com.example.mykotlinpractice.constructoe

fun main(){


    val exam3 = Exam3("Sanj",12)
}

class Exam3 constructor(var name:String,var age:Int){


   fun  showInfo(){
        println("name is $name and age is $age")
    }


    }

