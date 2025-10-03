package com.example.mykotlinpractice.listmap

class MapEx {
}



fun main(){
   /* val immutableMap = mapOf("us" to "United state", "in" to "India")
    println(immutableMap)

    println(immutableMap.keys)
    println(immutableMap.values)
    println(immutableMap["us"])


    for ( (key,value ) in immutableMap){
        println("$key = $value")
    }

    */



    val mutableMap = mutableMapOf<Int,String>()

    mutableMap.put(1,"Ram")
    mutableMap.put(2,"Sham")
    mutableMap[3]="Mohan"

    println(mutableMap)

    mutableMap[1] = "Ram Kumar"

    println(mutableMap)

    println(mutableMap.containsKey(1))





}