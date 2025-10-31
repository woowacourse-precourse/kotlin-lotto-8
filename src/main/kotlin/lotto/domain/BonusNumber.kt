package lotto.domain

import lotto.exception.ErrorMessage.*
import lotto.view.LottoText

@JvmInline
value class BounceNumber private constructor(val value: Int) {
    companion object {
        fun parseBounceNumber(input: String): BounceNumber {
            val parseNumber = input.toIntOrNull()
            require(parseNumber != null) { INVALID_NUMBER_INPUT }
            require(parseNumber in (LottoText.MIN..LottoText.MAX)) { LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45 }
            return BounceNumber(parseNumber)
        }
    }
}