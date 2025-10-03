package com.example.mykotlinpractice.operator

fun main() {

    var a =10
    println(a++)// 10    //post increment
    println(a)//11     println function pehle a ko user kr raha hai fir memory mein a ki value increment ho rahi hai

    var b =10
    println(++b) // 11  pre increment

    var c =10
    println(c++ + ++c)   // 10+12 =22

    var e =10
    println(e++ + e++)   // 21




}