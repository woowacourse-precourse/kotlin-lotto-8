package lotto.util

class Parser {

    fun parseNumber(input: String): Int {
        val number = input.trim()
        return number.toInt()
    }

    fun parseWinningNumber(input: String): List<Int> {
        val numbers = input.trim()
        val result = numbers.split(",")
        return result.map { it.toInt() }
    }
}