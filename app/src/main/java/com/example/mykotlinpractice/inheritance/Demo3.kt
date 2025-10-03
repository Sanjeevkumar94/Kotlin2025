package com.example.mykotlinpractice.inheritance

class Person2(val name: String, val age: Int, val city: String) {
    // Secondary constructor 1
    constructor(name: String, age: Int) : this(name, age, "Unknown") {
        println("Secondary constructor 1 called")
    }

    // Secondary constructor 2
    constructor(name: String) : this(name, 18) {
        println("Secondary constructor 2 called")
    }
}

fun main() {
    val p1 = Person2("John")
}