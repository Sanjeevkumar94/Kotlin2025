package com.example.mykotlinpractice.typecasting

class TypeCasting {

    fun checkTypeIs(obj:Any){
        if(obj is String){
            println("String length is ${obj.length}")
        } else{
            println("This is not string")
        }
    }

    fun checkTypeIsNot(obj: Any){
        if(obj !is String){
            println("This is not string")
        } else{
            println("This is string")
        }
    }

    fun checkTypeAs(obj: Any){
        val newObj = obj as String
        println(newObj.length)
    }

    fun checkTypeAsSafe(obj: Any){
        val newObj = obj as? String
        println(newObj?.length ?: "Not String")
    }

    fun checkDataType(obj: Any){

       val result =  when(obj){
            is String-> "This is String"
            is Int->"this is Int"
           else->"Nothing"
        }

        println(result)
    }


}


fun main(){
   val typeCasting = TypeCasting()
//    typeCasting.checkTypeIs("123")
//    typeCasting.checkTypeIsNot(123)
//    typeCasting.checkTypeAs("123")
//    typeCasting.checkTypeAsSafe(123)
    typeCasting.checkDataType(123)
}