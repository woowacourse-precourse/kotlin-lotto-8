package lotto.domain

class Money(private val amount: Int) {
    init {
        require(amount % 1000 == 0) { "[ERROR] 구입 금액은 1,000원 단위 입니다." }
    }

    fun getLottoCount(): Int = amount / 1000
}