package com.example.mykotlinpractice.gettersetter

class Demo3 {


    var i:Int=1
     /*   get() {
            return field+1
        }
*/

        set(value) {
            field = value+1

        }

}


fun main(){

    var demo3 = Demo3()

   demo3.i=1
    println(demo3.i)
}