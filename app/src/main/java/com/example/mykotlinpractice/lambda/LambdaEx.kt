package com.example.mykotlinpractice.lambda

fun main(){

    val lambda1 = { x:Int,y:Int-> x+y}
    val multilineLambda = {
        println("Hello i am multiline lambda")
        2
        "Hi"
    }

    val singleLambda = {x:Int->x*x}
    val withPredefineDataType:(Int)->Int = {x-> x*x}
    val withPredefineDataTypeDouble:(Int,Int)->Int = {x,y-> x*x}
    val withoutPredefineDataTypeDouble = {x:Int,y:Int-> x*y}
    val simpleSingle:(Int)->Int = {it+it}
    val sayHi = {message:String-> println("Hi $message") }
    val sayHiWithPredefineData:(String)->Unit={ message-> println("Hi $message") }

    calculationWithLambda(10,20,{x:Int,y:Int->x+y})
    calculationWithLambda(10,20){
        x:Int,y:Int->x+y
    }




}

fun calculationWithLambda(a:Int,b:Int,fn:(Int,Int)->Int){
    val result =fn(a,b)
    println(result)
}


