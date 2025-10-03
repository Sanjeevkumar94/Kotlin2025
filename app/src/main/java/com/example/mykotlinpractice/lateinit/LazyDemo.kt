package com.example.mykotlinpractice.lateinit



fun main(){


    var lazyDemo = LazyDemo()
    println( lazyDemo.name)
    println(lazyDemo.name)



}


class LazyDemo {

    val name:String by lazy {
        println("Initializing name...")
        "ram"
    }
}

