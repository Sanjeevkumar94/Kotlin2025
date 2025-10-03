package com.example.mykotlinpractice.overriding

open class Mobile(mobileName:String,cameraQuality:Int){
    var mobileName = mobileName
    var camera = cameraQuality
    open var price=8000
    open fun displayPhoneDetail()="Mobile name is $mobileName and Camera is $camera and Price is $price"
}


class POCO(mobileName: String,cameraQuality: Int):Mobile(mobileName,cameraQuality){


    override var price = super.price
        get() {
            return  field+2000
        }


    override fun displayPhoneDetail()="Mobile name is $mobileName and Camera is $camera and Price is $price"

}


fun main(){
    var myPhone = POCO("POCO",52)
    println( myPhone.displayPhoneDetail())
    var basisPhone =  Mobile("Testing Mobile",12)
    println( basisPhone.displayPhoneDetail())

}