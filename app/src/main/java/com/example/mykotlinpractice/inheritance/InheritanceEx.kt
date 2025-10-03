package com.example.mykotlinpractice.inheritance

open class InheritanceEx {
    fun showInfo()= println("Hello")
}


class A :InheritanceEx(){
}


fun main(){
    var d = A()
    d.showInfo()
}