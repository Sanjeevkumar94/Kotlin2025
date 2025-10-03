package com.example.mykotlinpractice.trycatch

class TryCatchEx {
}



fun main(){

    var arr = arrayOf(1,2,3)

    try {
        println(arr[1])
        println("it will work or not ")
    }
    catch (ex:NullPointerException){

    }
    catch (e:Exception){
        println(e.message)
    } finally {

        println("Finally it will work always")
    }
    println("it will work")

}