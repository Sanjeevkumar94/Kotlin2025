package com.example.mykotlinpractice.operator

fun main() {

    var above70PerMarks=false
    var isProgramming=true

    var isResult = above70PerMarks || isProgramming   // true
    var isResult2 = above70PerMarks && isProgramming   // false

    println(isResult)
}