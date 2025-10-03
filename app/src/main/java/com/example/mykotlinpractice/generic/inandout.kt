package com.example.mykotlinpractice.generic


interface Producer<out O,in i>{
    fun product():O
    fun setProduct(value:i)

}

class StringProducer:Producer<String,String>{
    var myName:String=""
    override fun product(): String  = myName
    override fun setProduct(value: String) {
        myName = value
    }
}


fun main(){
    val obj:Producer<String,String> = StringProducer()
    obj.setProduct("Sanjeev")
    println(obj.product())
}