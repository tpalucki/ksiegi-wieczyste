package io.tpalucki

import jakarta.inject.Singleton

@Singleton
class KwBuilder {
    fun getControlNumber(kwBase: String): Result<String> {
        val wartosciZnakow =
            mapOf(
                '0' to 0,
                '1' to 1,
                '2' to 2,
                '3' to 3,
                '4' to 4,
                '5' to 5,
                '6' to 6,
                '7' to 7,
                '8' to 8,
                '9' to 9,
                'X' to 10,
                'A' to 11,
                'B' to 12,
                'C' to 13,
                'D' to 14,
                'E' to 15,
                'F' to 16,
                'G' to 17,
                'H' to 18,
                'I' to 19,
                'J' to 20,
                'K' to 21,
                'L' to 22,
                'M' to 23,
                'N' to 24,
                'O' to 25,
                'P' to 26,
                'R' to 27,
                'S' to 28,
                'T' to 29,
                'U' to 30,
                'W' to 31,
                'Y' to 32,
                'Z' to 33,
                '/' to 0,
            )
        val wagi = listOf(1, 3, 7, 1, 0, 3, 7, 1, 3, 7, 1, 3, 7)
        var suma = 0

        var indeksWagi = 0
        for (znak in kwBase) {
            val wartoscZnaku =
                wartosciZnakow[znak.uppercaseChar()]
                    ?: return Result.failure(IllegalArgumentException()) // Obsługa nieznanego znaku
            suma += wartoscZnaku * wagi[indeksWagi % wagi.size]
            indeksWagi++
        }

        val controlSum = "${suma % 10}"
        return Result.success(controlSum)
    }

    fun appendControlNumber(kwBase: String): Result<String> = Result.success("$kwBase/${getControlNumber(kwBase).getOrThrow()}")

    fun generateBaseFor(
        code: String,
        number: Int,
    ): String {
        val numberFormatted = number.toEightChars()
        val kwBase = "$code/$numberFormatted"
        return kwBase
    }
}

private fun Int.toEightChars(): String = String.format("%08d", this)
