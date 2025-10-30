package lotto.domain

import lotto.exception.ErrorMessage

@JvmInline
value class Price private constructor(val value: Int) {
    companion object {

        private const val THOUSAND_WON = 1_000
        fun parse(input: String): Price {
            val convertInt =
                input.trim().toIntOrNull() ?: throw IllegalArgumentException(ErrorMessage.INVALID_PRICE_INPUT.message)

            require(convertInt > 0) { ErrorMessage.PRICE_MUST_BE_POSITIVE.message }

            require(convertInt % THOUSAND_WON == 0) { ErrorMessage.PRICE_MUST_BE_MULTIPLE_OF_1000_WON.message }

            return Price(convertInt)
        }
    }
}