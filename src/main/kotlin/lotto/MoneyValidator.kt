package lotto

object MoneyValidator {
    private const val ERROR_NAN = "[ERROR] 구입 금액은 숫자를 입력해야 합니다."
    private const val ERROR_UNIT = "[ERROR] 구입 금액은 1000 단위의 숫자를 입력해야 합니다." // 3. LOTTO_PRICE 상수를 메시지에 포함시킬 수도 있습니다.
    private const val ERROR_POSITIVE = "[ERROR] 구입 금액은 양수를 입력해야 합니다."
    private const val MIN_PURCHASE_AMOUNT = 0

    fun validate(input: String?): Int {
        val number = input?.toIntOrNull()
            ?: throw IllegalArgumentException(ERROR_NAN)

        require(number % Lotto.LOTTO_PRICE == 0) { ERROR_UNIT }
        require(number > MIN_PURCHASE_AMOUNT) { ERROR_POSITIVE }

        return number
    }
}