package lotto

object WinningNumberValidator {
    private const val ERROR_BLANK = "[ERROR] 당첨 번호를 입력해야 합니다."
    private const val ERROR_PARSE = "[ERROR] 당첨 번호는 공백 없는 숫자만 입력해야 합니다."
    private const val DELIMITER = ","

    fun validate(input: String?): Lotto {
        require(!input.isNullOrBlank()) { ERROR_BLANK } // 2. 상수 사용

        val numberStrings = input.split(DELIMITER) // 3. 상수 사용

        val numbers = parseNumbers(numberStrings)

        return Lotto(numbers)
    }

    private fun parseNumbers(numberStrings: List<String>): List<Int> {
        try {
            return numberStrings.map { it.trim().toInt() }
        } catch (e: NumberFormatException) {
            throw IllegalArgumentException(ERROR_PARSE)
        }
    }
}