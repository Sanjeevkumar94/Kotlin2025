package com.example.mykotlinpractice.objectDeclaration

fun main(){
    var student = object {
        var studentName:String = "Sanjeev"
        fun displayStudentName(){
            println(studentName)
        }
    }
    student.displayStudentName()
}