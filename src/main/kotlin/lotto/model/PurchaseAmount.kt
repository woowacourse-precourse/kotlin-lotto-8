package lotto.model

@JvmInline
value class PurchaseAmount(val value: Long) {
    fun getCount(): Int = (value / AMOUNT_UNIT).toInt()

    companion object {
        private const val AMOUNT_UNIT = 1000
    }
}