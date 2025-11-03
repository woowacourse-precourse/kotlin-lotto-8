package lotto.validator

import lotto.constant.LottoConstants

object InputValidator {
    fun validatePurchaseAmount(input: String): Int {
        val amount = input.toIntOrNull() ?: throw IllegalArgumentException(
            "[ERROR] 구입 금액은 숫자여야 합니다."
        )

        require(amount > 0) {
            "[ERROR] 구입 금액은 0보다 커야 합니다."
        }

        require(amount % LottoConstants.LOTTO_PRICE == 0) {
            "[ERROR] 구입 금액은 ${LottoConstants.LOTTO_PRICE}원 단위여야 합니다."
        }

        return amount
    }

    fun validateWinningNumbers(input: String): List<Int> {
        val numbers = parseNumbers(input)

        require(numbers.size == LottoConstants.LOTTO_NUMBER_COUNT) {
            "[ERROR] 당첨 번호는 ${LottoConstants.LOTTO_NUMBER_COUNT}개여야 합니다."
        }

        validateNumberRange(numbers)
        validateDuplication(numbers)

        return numbers
    }

    fun validateBonusNumber(input: String, winningNumbers: List<Int>): Int {
        val bonusNumber = input.toIntOrNull() ?: throw IllegalArgumentException(
            "[ERROR] 보너스 번호는 숫자여야 합니다."
        )

        require(bonusNumber in LottoConstants.MIN_LOTTO_NUMBER..LottoConstants.MAX_LOTTO_NUMBER) {
            "[ERROR] 보너스 번호는 ${LottoConstants.MIN_LOTTO_NUMBER}부터 ${LottoConstants.MAX_LOTTO_NUMBER} 사이의 숫자여야 합니다."
        }

        require(bonusNumber !in winningNumbers) {
            "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."
        }

        return bonusNumber
    }

    private fun parseNumbers(input: String): List<Int> {
        return try {
            input.split(",")
                .map { it.trim().toInt() }
        } catch (e: NumberFormatException) {
            throw IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다.")
        }
    }

    private fun validateNumberRange(numbers: List<Int>) {
        require(numbers.all { it in LottoConstants.MIN_LOTTO_NUMBER..LottoConstants.MAX_LOTTO_NUMBER }) {
            "[ERROR] 로또 번호는 ${LottoConstants.MIN_LOTTO_NUMBER}부터 ${LottoConstants.MAX_LOTTO_NUMBER} 사이의 숫자여야 합니다."
        }
    }

    private fun validateDuplication(numbers: List<Int>) {
        require(numbers.size == numbers.toSet().size) {
            "[ERROR] 로또 번호는 중복될 수 없습니다."
        }
    }
}