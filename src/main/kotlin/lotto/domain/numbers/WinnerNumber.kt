package lotto.domain.numbers

import lotto.domain.numbers.Numeric

@JvmInline
value class WinnerNumber(private val value: Int) : Numeric {
    override fun asInt(): Int {
        return value
    }
}