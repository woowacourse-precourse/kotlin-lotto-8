package lotto.domain

import lotto.exception.ErrorMessage.*
import lotto.view.LottoText

@JvmInline
value class BonusNumber private constructor(val value: Int) {
    companion object {
        fun parseBounceNumber(input: String): BonusNumber {
            val parseNumber = input.toIntOrNull()
            require(parseNumber != null) { INVALID_NUMBER_INPUT.message }
            require(parseNumber in (LottoText.MIN..LottoText.MAX)) { LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45.message }
            return BonusNumber(parseNumber)
        }
    }
}