package com.example.mykotlinpractice.lateinit


fun main(){

    var lateinitEx = LateinitEx()
    lateinitEx.display()

}


class LateinitEx {

    lateinit var message:String

    fun display(){
        if(::message.isInitialized){
            println(message)
        } else{
            println("Not Intilaized")
        }

        println(message)
    }


}



