package com.example.mykotlinpractice.lambda

import android.util.Printer
import android.view.View
import android.widget.Button

class CallBackWithLambda(val clickCallBack:(String)->Unit) {
    fun clickButton(){
        clickCallBack("Mohan")
    }
}

fun main(){
    CallBackWithLambda({message:String-> println("Hi $message") }).clickButton()
    CallBackWithLambda { println("Hi $it") }.clickButton()

}



