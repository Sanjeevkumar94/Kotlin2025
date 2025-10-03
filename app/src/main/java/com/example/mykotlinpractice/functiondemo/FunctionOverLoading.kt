package com.example.mykotlinpractice.functiondemo

fun  main(){
    println("Sum is ${addition(a=1,b=20)}")
    println("Sum is ${addition(b=1.1f,a=2.2f)}")
}

fun addition(a:Int,b:Int) = a+b
fun addition(a:Float,b:Float)=a+b