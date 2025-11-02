package lotto.util

import lotto.Lotto

object InputValidator {
    fun validatePriceInput(input: String): Int {
        require(input.all { it.isDigit() }) { ErrorMessages.format(ErrorMessages.INVALID_NUMBER) }
        val price = input.toInt()
        require(price >= 1000) { ErrorMessages.format(ErrorMessages.PRICE_MINIMUM) }
        require(price % 1000 == 0) { ErrorMessages.format(ErrorMessages.INVALID_PRICE_UNIT) }
        return price
    }

    fun validateWinningNumberInput(input: String): List<Int> {
        val numbers = input.split(",")
            .map {
                it.trim().toIntOrNull()
                    ?: throw IllegalArgumentException(ErrorMessages.format(ErrorMessages.INVALID_NUMBER))
            }
        Lotto(numbers)
        return numbers
    }

    fun validateBonusNumberInput(input: String, winningNumber: List<Int>): Int {
        val number =
            input.toIntOrNull() ?: throw IllegalArgumentException(ErrorMessages.format(ErrorMessages.INVALID_NUMBER))
        require(number !in winningNumber) { ErrorMessages.format(ErrorMessages.BONUS_DUPLICATE) }
        require(number in 1..45) { ErrorMessages.format(ErrorMessages.OUT_OF_RANGE) }
        return number
    }
}