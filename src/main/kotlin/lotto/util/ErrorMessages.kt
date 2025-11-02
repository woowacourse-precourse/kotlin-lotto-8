package lotto.util

object ErrorMessages {
    private const val PREFIX = "[ERROR]"

    fun format(message: String): String = "$PREFIX $message"

    // 구입 금액 관련
    const val INVALID_NUMBER = "숫자만 입력 가능합니다."
    const val INVALID_PRICE_UNIT = "1000원 단위로 입력해야 합니다."
    const val PRICE_MINIMUM = "최소 1000원 이상 입력해야 합니다."

    // 로또 번호 관련
    const val LOTTO_SIZE = "당첨 번호는 6개여야 합니다."
    const val DUPLICATE_NUMBERS = "당첨 번호는 모두 달라야 합니다."
    const val OUT_OF_RANGE = "1~45 사이의 숫자만 입력해야 합니다."
    const val BONUS_DUPLICATE = "당첨 번호가 아닌 번호를 입력해야 합니다."
}