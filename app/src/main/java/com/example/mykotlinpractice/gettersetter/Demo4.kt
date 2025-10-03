package com.example.mykotlinpractice.gettersetter

class Demo4 {

    var modifyAge=0

    var myAge:Int=0
        set(value) {
            modifyAge = value + 10
            field = modifyAge
        }


}


fun main(){

    var demo4 = Demo4()
    demo4.myAge =10
    println(demo4.myAge)
    println(demo4.modifyAge)



}