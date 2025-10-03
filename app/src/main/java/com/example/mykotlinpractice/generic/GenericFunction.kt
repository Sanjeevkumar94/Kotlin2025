package com.example.mykotlinpractice.generic

class GenericFunction {
    fun <T> getGenericValue(name:T){
        println(name)
    }

    fun <T:Int> getGenericValueConstraints(name:T){
        println(name)
    }

}


fun main(){
    GenericFunction().apply {
        getGenericValue(123)
        getGenericValue("Hiiii")
        getGenericValueConstraints(12)
    }
}