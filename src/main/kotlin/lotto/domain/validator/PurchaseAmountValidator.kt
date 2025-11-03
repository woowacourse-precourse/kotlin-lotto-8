package lotto.domain.validator

object PurchaseAmountValidator {
    private const val UNIT = 1000
    private const val MIN_AMOUNT = 1000

    fun validate(input: String): Int {
        val amount = input.toIntOrNull()
            ?: throw IllegalArgumentException("구입 금액은 숫자여야 합니다.")

        require(amount >= MIN_AMOUNT) { "구입 금액은 ${MIN_AMOUNT}원 이상이어야 합니다." }
        require(amount % UNIT == 0) { "구입 금액은 ${UNIT}원 단위여야 합니다." }

        return amount
    }
}
