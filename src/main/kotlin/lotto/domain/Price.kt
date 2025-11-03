package lotto.domain

import lotto.exception.ErrorMessage
import lotto.domain.lotto.LottoText.THOUSAND_WON

@JvmInline
value class Price private constructor(val value: Int) {
    companion object {
        fun parse(input: String): Price {
            val convertInt =
                input.trim().toIntOrNull() ?: throw IllegalArgumentException(ErrorMessage.INVALID_NUMBER_INPUT.message)

            require(convertInt > 0) { ErrorMessage.PRICE_MUST_BE_POSITIVE.message }

            require(convertInt % THOUSAND_WON == 0) { ErrorMessage.PRICE_MUST_BE_MULTIPLE_OF_1000_WON.message }

            return Price(convertInt)
        }
    }
}