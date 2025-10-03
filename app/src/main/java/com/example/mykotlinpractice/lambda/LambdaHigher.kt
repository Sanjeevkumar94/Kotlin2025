package com.example.mykotlinpractice.lambda



fun main(){

println( calculateInterest(1000.0,5.0,2.0){ x, y, z-> (x*y)/100})
}



 fun calculateInterest(principal: Double, rate: Double, time: Double, interest:(Double,Double,Double)->Double): Double {
    return interest(principal,rate,time)
}



