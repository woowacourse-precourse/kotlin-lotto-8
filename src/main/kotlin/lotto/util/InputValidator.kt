package lotto.util

import lotto.util.Constants.LOTTO_NUMBER_COUNT
import lotto.util.Constants.MAX_LOTTO_NUMBER
import lotto.util.Constants.MIN_LOTTO_NUMBER
import lotto.util.ErrorMessages.ERROR_BONUS_DUPLICATE_WINNING
import lotto.util.ErrorMessages.ERROR_BONUS_RANGE
import lotto.util.ErrorMessages.ERROR_IS_BLANK
import lotto.util.ErrorMessages.ERROR_NOT_A_NUMBER
import lotto.util.ErrorMessages.ERROR_PURCHASE_MINIMUM
import lotto.util.ErrorMessages.ERROR_PURCHASE_NOT_A_NUMBER
import lotto.util.ErrorMessages.ERROR_PURCHASE_UNIT
import lotto.util.ErrorMessages.ERROR_WINNING_COUNT
import lotto.util.ErrorMessages.ERROR_WINNING_DUPLICATE
import lotto.util.ErrorMessages.ERROR_WINNING_RANGE

object InputValidator {
    fun validatePurchaseAmount(input: String): Int {
        require(input.isNotBlank()) { ERROR_IS_BLANK }

        val purchaseAmount = input.toIntOrNull() ?: throw IllegalArgumentException(ERROR_PURCHASE_NOT_A_NUMBER)

        require(purchaseAmount >= 1000) { ERROR_PURCHASE_MINIMUM }
        require(purchaseAmount % 1000 == 0) { ERROR_PURCHASE_UNIT }

        return purchaseAmount
    }

    fun validateWinningNumbers(input: String): IntArray {
        val numberStrings = input.split(",")

        require(numberStrings.size == LOTTO_NUMBER_COUNT) { ERROR_WINNING_COUNT }

        val numbers = numberStrings.map {
            it.trim().toIntOrNull() ?: throw IllegalArgumentException(ERROR_NOT_A_NUMBER)
        }

        require(numbers.all { it in MIN_LOTTO_NUMBER..MAX_LOTTO_NUMBER }) { ERROR_WINNING_RANGE }
        require(numbers.toSet().size == LOTTO_NUMBER_COUNT) { ERROR_WINNING_DUPLICATE }

        return numbers.toIntArray()
    }

    fun validateBonusNumber(input: String, winningNumbers: IntArray): Int {
        require(input.isNotBlank()) { ERROR_IS_BLANK }

        val bonusNumber = input.toIntOrNull() ?: throw IllegalArgumentException(ERROR_NOT_A_NUMBER)

        require(bonusNumber in MIN_LOTTO_NUMBER..MAX_LOTTO_NUMBER) { ERROR_BONUS_RANGE }
        require(bonusNumber !in winningNumbers) { ERROR_BONUS_DUPLICATE_WINNING }

        return bonusNumber
    }
}
