package com.example.mykotlinpractice.EnumEx



enum class Direction{
    NORTH,SOUTH,WEST,EAST
}


fun moveDirection(direction: Direction):String{

  return when(direction){
        Direction.NORTH-> "North Side"
        Direction.EAST->"East Side"
        Direction.WEST->"West Side"
        Direction.SOUTH->"South Side"
    }
}


fun main(){
    println(" You are Walking ${moveDirection(Direction.NORTH)}")

}




