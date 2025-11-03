package lotto.domain.validator

object WinningNumberValidator {
    private const val LOTTO_NUMBERS_COUNT = 6
    private const val LOTTO_NUMBER_MIN = 1
    private const val LOTTO_NUMBER_MAX = 45
    private const val DELIMITER = ","

    fun validate(input: String): List<Int> {
        val numberStrings = input.split(DELIMITER)
        val numbers = parseNumbers(numberStrings)
        validateCount(numbers)
        validateRange(numbers)
        validateUniqueness(numbers)
        return numbers
    }

    private fun parseNumbers(numberStrings: List<String>): List<Int> {
        return numberStrings.map {
            it.trim().toIntOrNull() ?: throw IllegalArgumentException("당첨 번호는 숫자여야 합니다.")
        }
    }

    private fun validateCount(numbers: List<Int>) {
        require(numbers.size == LOTTO_NUMBERS_COUNT) { "당첨 번호는 ${LOTTO_NUMBERS_COUNT}개여야 합니다." }
    }

    private fun validateRange(numbers: List<Int>) {
        require(numbers.all { it in LOTTO_NUMBER_MIN..LOTTO_NUMBER_MAX }) { "당첨 번호는 ${LOTTO_NUMBER_MIN}부터 ${LOTTO_NUMBER_MAX} 사이의 숫자여야 합니다." }
    }

    private fun validateUniqueness(numbers: List<Int>) {
        require(numbers.toSet().size == numbers.size) { "당첨 번호는 중복될 수 없습니다." }
    }
}
