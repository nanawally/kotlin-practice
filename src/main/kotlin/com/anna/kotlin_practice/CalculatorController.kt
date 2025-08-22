package com.anna.kotlin_practice

import org.springframework.web.bind.annotation.*

@RestController
class CalculatorController {

    @GetMapping("/add")
    fun add(): Int {
        return 2 + 2
    }

    @GetMapping("/subtract")
    fun subtract(): Int {
        return 5 - 3
    }

    @GetMapping("/multiply")
    fun multiply(): Int {
        return 3 * 5
    }

    @GetMapping("/divide")
    fun divide(): Double {
        return 50.0 / 30
    }

}