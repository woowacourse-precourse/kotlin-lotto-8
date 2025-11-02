package lotto

import lotto.Lotto.Companion.MAX_NUMBER
import lotto.Lotto.Companion.MIN_NUMBER

object BonusNumberValidator {
    private const val ERROR_NAN = "[ERROR] 보너스 번호는 숫자를 입력해야 합니다."
    private const val ERROR_RANGE = "[ERROR] 보너스 번호는 1 이상 45 이하의 정수를 입력해야 합니다."
    private const val ERROR_DUPLICATE = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."

    fun validate(input: String?, lotto: Lotto): Int {
        val bonusNumber = input?.toIntOrNull()
            ?: throw IllegalArgumentException(ERROR_NAN)

        require(bonusNumber in MIN_NUMBER..MAX_NUMBER) { ERROR_RANGE }
        require(!lotto.contains(bonusNumber)) { ERROR_DUPLICATE }

        return bonusNumber
    }
}