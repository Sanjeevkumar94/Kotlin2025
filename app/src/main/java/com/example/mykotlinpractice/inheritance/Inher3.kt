package com.example.mykotlinpractice.inheritance



open class  Phone(phone: String){

    init {
        println("Phone init called")
    }

    constructor(name:String,chargerSize:Int):this(name){

        println("Phone  Constructor called")

    }
    var phoneName:String=phone
    fun displayPhoneName()="Phone Name is $phoneName"
}

class SamsungPhone:Phone{

    init {
        println("Samsung init called")
    }

    constructor(name:String,chargerSize:Int):super(name,chargerSize){
        println("Samsung Constructor called")
    }

    constructor(cameraSize:Int):this("Samsung Phone",45){

    }
}

fun main(){
    var phone = SamsungPhone(50)
    println( phone.displayPhoneName())
}

