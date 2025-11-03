package lotto.domain.numbers

@JvmInline
value class WinnerNumber(private val value: Int) : Numeric {
    override fun asInt(): Int {
        return value
    }
}