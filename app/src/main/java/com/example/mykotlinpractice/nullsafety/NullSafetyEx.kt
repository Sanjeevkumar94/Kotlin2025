package com.example.mykotlinpractice.nullsafety

class NullSafetyEx {
}



fun main(){

    var firstName = "Sanjeev"  // No Nullable
    var lastName:String?=null // Nullable


    if (lastName != null) {
        println( lastName.toUpperCase())
    }

    println( lastName?.toUpperCase())

   lastName?.let {
    println(it.toUpperCase())
   }


    var valueLastName = lastName?:0

    println(valueLastName)


}