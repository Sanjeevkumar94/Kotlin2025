package com.example.mykotlinpractice.gettersetter


fun main(){

    var getterSetter = GetterSetter()
    getterSetter.myAge=15
    println(getterSetter.myAge)
    println(getterSetter.canVote)
}



class GetterSetter {
    var myAge=0
        set(value) {
            field = if(value<=18) value else value-5
        }


    val canVote:Boolean
        get()=myAge>18



}




