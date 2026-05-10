package com.gramaangana.utils

import java.time.LocalDate
import kotlin.random.Random

object ComplaintIDGenerator {
    fun generate(): String = "GA-${LocalDate.now().year}-${Random.nextInt(10000, 99999)}"
}
