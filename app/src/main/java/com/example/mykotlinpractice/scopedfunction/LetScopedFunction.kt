package com.example.mykotlinpractice.scopedfunction



fun main(){

    val employee = EmployeeLet().apply {
        name = "Sanjeev"
        age = 19
    }

   employee.let {
        println("Your name  is ${it.name} and age is ${it.age}")
       "Hi"
    }


//    with null /////////////////////////////////////////////

    var nullEmployee:Employee? = null

    nullEmployee?.let {
        println("${it.age}")
    }


}

data class EmployeeLet(var name:String="", var age: Int=0)

