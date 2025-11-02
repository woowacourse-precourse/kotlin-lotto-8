package lotto.domain

@JvmInline
value class PurchaseAmount(val value: Long) {
    fun getCount(): Int = (value / 1000).toInt()
}