package com.example.mykotlinpractice.scopedfunction

fun main(){


    Employee().apply {
        name = "Sanjeev"
        age = 10
        showNameAndAge()
    }


}




data class Employee(var name:String="", var age: Int=0) {


    fun showNameAndAge(){
        println("Name is $name and age is $age")
    }




}

