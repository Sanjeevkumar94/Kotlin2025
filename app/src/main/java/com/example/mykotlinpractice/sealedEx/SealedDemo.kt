package com.example.mykotlinpractice.sealedEx



sealed class Result {
    class Success(var data:String):Result()
    class Error(var error:String):Result()
}




fun getRespnse(result: Result):String{

  return  when(result){
        is Result.Success ->  result.data
      is Result.Error -> result.error
  }
}

fun main(){
    println( getRespnse(Result.Success("Fetch Data")))
}



