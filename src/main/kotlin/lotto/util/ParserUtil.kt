package lotto.util

object ParserUtil {

    fun parseLottoNumbers(input: String): List<Int> {
        return input.split(",")
            .map {
                val trimmed = it.trim()
                parseToInt(trimmed)
            }
    }

    fun parseToInt(input: String): Int {
        try {
            return input.toInt()
        } catch (_: NumberFormatException) {
            throw IllegalArgumentException("[ERROR] 정상적인 값이 아닙니다.")
        }
    }
}