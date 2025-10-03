package com.example.mykotlinpractice.filter

fun main(){

    val student9List = arrayListOf<Student9>()
    val student10List = arrayListOf<Student10>()

    (1..10).forEach { i ->
        student9List.add(Student9("Student $i"))
    }

    student9List.map {
            student10List.add(Student10(it.name,it.hashCode()))

    }

    println(student10List)
}


data class Student9(var name:String)
data class Student10(var name:String, var rollNo:Int)

