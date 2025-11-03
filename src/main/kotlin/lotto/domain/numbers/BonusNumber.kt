package lotto.domain.numbers

import lotto.domain.lotto.LottoText
import lotto.domain.numbers.Numeric
import lotto.exception.ErrorMessage

@JvmInline
value class BonusNumber private constructor(private val value: Int) : Numeric {
    override fun asInt(): Int {
        return value
    }

    companion object {
        fun parseBonusNumber(input: String): BonusNumber {
            val parseNumber = input.toIntOrNull()
            require(parseNumber != null) { ErrorMessage.INVALID_NUMBER_INPUT.message }
            require(parseNumber in (LottoText.MIN..LottoText.MAX)) { ErrorMessage.LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45.message }
            return BonusNumber(parseNumber)
        }
    }
}