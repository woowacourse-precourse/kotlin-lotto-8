package lotto.domain.result

@JvmInline
value class WinnerNumber(private val value: Int) : Numeric {
    override fun asInt(): Int {
        return value
    }
}