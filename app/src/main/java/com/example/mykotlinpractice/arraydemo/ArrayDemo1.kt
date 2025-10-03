package com.example.mykotlinpractice.arraydemo


fun main(){
    var array1 = arrayOf("Ram","Sham")
    for (i in array1){
        println(i)
    }
    for (  (index,value) in array1.withIndex()){
        println("$index  - $value")
    }

    println(array1.get(0))
    println(array1[1])

    array1[0] = "Krishna"
    println(array1[0])

    println(array1.size)

}

