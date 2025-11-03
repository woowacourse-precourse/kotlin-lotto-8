package lotto.domain.result

import lotto.exception.ErrorMessage
import lotto.domain.lotto.LottoText
import lotto.domain.lotto.LottoText.DELIMITER

@JvmInline
value class WinnerNumbers private constructor(val value: List<Int>) {

    init {
        require(value.toSet().size == value.size) { ErrorMessage.DUPLICATE_NUMBERS_NOT_ALLOWED.message}
    }

    companion object {
        fun parseNumbers(input: String): WinnerNumbers {
            val numberTokens = input.split(DELIMITER)
            require(numberTokens.size == 6) { ErrorMessage.LOTTO_NUMBERS_MUST_BE_6.message }
            val numbers = numberTokens.map { value ->
                val number = value.trim().toIntOrNull()
                require(number != null) { ErrorMessage.INVALID_NUMBER_INPUT.message }
                require(number in LottoText.MIN..LottoText.MAX) { ErrorMessage.LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45.message }
                number
            }
            return WinnerNumbers(numbers)
        }
    }
}