package com.anna.kotlin_practice

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KotlinPracticeApplication

fun main(args: Array<String>) {
    val test = Testing()
    test.add()
    test.write()
    test.lastArrayElement()
    test.forLoops()
    test.arrayLoops()
    test.sizedArray()
    runApplication<KotlinPracticeApplication>(*args)
}
