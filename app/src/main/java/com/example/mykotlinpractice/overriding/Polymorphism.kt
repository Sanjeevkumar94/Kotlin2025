package com.example.mykotlinpractice.overriding

open class Shape{
    open fun area():Double{
        return 0.0
    }
}


class Circle(val radius:Double):Shape(){
    override fun area(): Double {
        return Math.PI*radius*radius
    }
}
class Square(val side:Double):Shape(){
    override fun area(): Double {
        return side*side
    }
}

fun calculateArea(shapes: Array<Shape>){
    for (shape in shapes ){
        println(shape.area())
    }
}

fun main(){
    calculateArea(arrayOf(Circle(5.0),Square(5.0)))
}

