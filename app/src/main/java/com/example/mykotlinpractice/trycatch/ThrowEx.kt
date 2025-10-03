package com.example.mykotlinpractice.trycatch

fun canVote(age:Int){
    if(age<18){
        throw IllegalArgumentException("age should be greater then 18")
    } else{
        print("yes u can vote")
    }

}

fun main(){
    try {
        canVote(19)
    } catch (e:Exception){
        println(e.message)
    }
}