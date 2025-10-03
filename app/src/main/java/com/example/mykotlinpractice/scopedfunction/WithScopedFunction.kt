package com.example.mykotlinpractice.scopedfunction



data class User(var name: String="", var age: Int=0)



fun main(){

    val user  = User()


    with(user){
        name = "Snjeev Kumar"

    }

    user.run {
        name = "Snjeev Kumar"
    }

    user.also {
        it.name = "Mohan"
    }
    println(user.name)

}