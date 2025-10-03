package com.example.mykotlinpractice.lambda



fun interface MyInterface{
    fun display(name:String)
}
class LambdaWithInterface(val myInterface: MyInterface) {

    fun clickName(){
        myInterface.display("Mohan")
    }
}




fun main(){
    LambdaWithInterface({message-> println("hi  $message") })
}