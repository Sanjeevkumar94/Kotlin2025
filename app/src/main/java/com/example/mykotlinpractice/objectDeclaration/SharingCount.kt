package com.example.mykotlinpractice.objectDeclaration

fun main(){
    SharingCount.clickOnFBLikes()
    SharingCount.clickOnFBLikes()
    SharingCount.clickOnFBLikes()
    SharingCount.clickOnInstaLikes()
    SharingCount.display()
}

object SharingCount {
    private var fbLikes:Int=0
    private var InstaLikes:Int=0
    fun clickOnFBLikes()= ++fbLikes
    fun clickOnInstaLikes() = ++InstaLikes

    fun display(){
        println("Your fb like is $fbLikes and insta like is $InstaLikes")
    }
}


