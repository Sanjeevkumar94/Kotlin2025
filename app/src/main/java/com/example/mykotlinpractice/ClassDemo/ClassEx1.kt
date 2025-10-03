package com.example.mykotlinpractice.ClassDemo


fun main(){
    val student1 = ClassEx1("Pooja Kumar",5)
    student1.showStudentDetail()

    val student2 = ClassEx1("Sanjeev Kumar",10)
    println(student2.studentName)
    println(student2.rollNo)
}


class ClassEx1(var studentName:String,var rollNo:Int){
    fun showStudentDetail(){
        println("Student Name is $studentName and Roll No is $rollNo")
    }

}