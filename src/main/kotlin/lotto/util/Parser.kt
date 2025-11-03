package lotto.util

class Parser {

    fun parseNumber(input: String): Int {
        val number = input.trim()
        return number.toInt()
    }

    fun parseWinningNumber(input: String): List<Int> {
        val numbers = input.trim()
        val result = numbers.split(",")
        return result.map {
            it.trim().toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.")
        }
    }
}