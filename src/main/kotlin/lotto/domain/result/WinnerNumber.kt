package lotto.domain.result

import lotto.exception.ErrorMessage.INVALID_NUMBER_INPUT
import lotto.exception.ErrorMessage.LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45

@JvmInline
value class WinnerNumber private constructor(private val value: Int) : Numeric {
    override fun asInt(): Int {
        return value
    }

    init {
        require(value in 1..45) { LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45.message }
    }

    companion object {
        fun valueOf(value: String): WinnerNumber {
            val number = value.trim().toIntOrNull()
            require(number != null) { INVALID_NUMBER_INPUT.message }
            return WinnerNumber(number)
        }
    }
}