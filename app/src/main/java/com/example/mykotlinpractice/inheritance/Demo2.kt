package com.example.mykotlinpractice.inheritance



open class Person(name:String,age:Int){
    var name:String =name
    var age:Int = age

    fun showInfo(){
        println("Your name is $name and age is $age")
    }

}

class Teacher(name:String,age:Int,var salary:Int):Person(name,age){
    fun showAllDetailWithSalary(){

        this.showInfo()
        println("salary is $salary")
    }

}



fun main(){
    var ram = Teacher("Ram",12,35000)
    ram.showAllDetailWithSalary()
}