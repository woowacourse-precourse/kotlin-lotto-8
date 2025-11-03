package lotto.util


class Parser {
    fun parseNumber(input: String): Int {
        val number = input.trim()
        return number.toInt()
    }

    fun parseWinningNumber(input: String): List<Int> {
        val numbers = input.trim()
        val result = numbers.split(SPLIT_DELIMITER)
        return result.map {
            it.trim().toIntOrNull() ?: throw IllegalArgumentException(NOT_NUMBER_MESSAGE)
        }
    }

    companion object {
        private const val NOT_NUMBER_MESSAGE = "[ERROR] 당첨 번호는 숫자여야 합니다."
        private const val SPLIT_DELIMITER = ","
    }
}