package com.example.mykotlinpractice.dataclass

data class DataClassDemo(val name:String,val age:Int)

fun main(){

    val p1 = DataClassDemo("Sanjeev",30)
//    println(p1) //DataClassDemo(name=Sanjeev, age=30)

    val p3 =  p1.copy(age = 29)

    println(p3)

    val(id,name) = p1    //de structuring

    println(p1.component1())
    println(p1.component2())

}