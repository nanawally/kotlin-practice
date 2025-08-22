package com.anna.kotlin_practice

class Testing (
    val intName: Int = 1,
    val stringName: String = "benny",
    val doubleName: Double = 2.5,
    val longName: Long = 5,
    val booleanName: Boolean = false,
    val myArray: IntArray = intArrayOf(1, 2, 3),
    val myArrayList: ArrayList<Int> = arrayListOf(5, 10, 15)
) {

    fun add(){
        println(intName + doubleName)
    }

    fun write(){
        println(stringName + longName + booleanName)
    }

    fun lastArrayElement(){
        println(myArray.last())
        println(myArrayList.last())
    }

    fun arrayLoops(){
        for (i in myArray){
            println(i)
        }

        for (i in myArrayList){
            println(i)
        }
    }

    fun forLoops(){
        for (i in 0..25) println(i)
        for (i in 20 downTo 5) println(i)
        for (i in 0..50 step 2) println(i)
    }

    fun sizedArray(){
        val mySizedArray = IntArray(5)
        println(mySizedArray.joinToString())
    }


}
/*// Creates an array of Int of size 5 with the values initialized to zero
val exampleArray = IntArray(5)
println(exampleArray.joinToString())
// 0, 0, 0, 0, 0

Med en vanlig array,
sätt en ‘initial’ storlek på arrayen.
Därefter, sätt alla dessa värden med en int.*/