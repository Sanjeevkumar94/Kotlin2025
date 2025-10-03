package com.example.mykotlinpractice.gettersetter

class Demo2 {

    var age: Int = 18
        get() {
            return field +2
        }
        set(value) {
            field = if (value >= 0) value else throw IllegalArgumentException("Age cannot be negative")
        }

}


fun main(){
    val person = Demo2()
    println(person.age) // Calls getter
    try {
        person.age = -1 // Calls setter
        println(person.age)
    }catch (e:Exception){
        println(e.message)
    }


}