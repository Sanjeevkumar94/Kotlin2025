package com.example.mykotlinpractice.trycatch

class RunCatching {

fun functionHandling(){

   /* val result = kotlin.runCatching {
        "abc".toInt()
    }

    result.onSuccess {
        println("Parsed successfully: $it")
    }
        .onFailure {
            println("Error occurred: ${it.message}")
        }

*/

    val number = kotlin.runCatching {  "abc".toInt() }.getOrNull()
    println(number)


}



}


fun main(){

    var obj = RunCatching()
    obj.functionHandling()
}



