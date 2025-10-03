package com.example.mykotlinpractice.filter

fun main(){

    val userList = ArrayList<UserModel>()
    userList.add(UserModel("Mohan",true))
    userList.add(UserModel("Ram",false))
    userList.add(UserModel("Sham", true))
    val activeUserList = userList.filter { it.isActive }
    println(activeUserList)


}


data class UserModel(val name:String,val isActive:Boolean)