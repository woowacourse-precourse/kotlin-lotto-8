package lotto.validator

import lotto.util.Parser
import lotto.util.Constants

class InputValidator(private val parser: Parser) {
    fun validatePurchaseAmount(input: String) {
        CommonInputValidator.validateNotEmpty(input)
        CommonInputValidator.validateNumber(input)
        validatePurchaseAmountUnit(input)
        validatePositiveNumber(input)
    }

    fun validateWinningNumbers(input: String) {
        CommonInputValidator.validateNotEmpty(input)
        validateNumberListFormat(input)
        val numbers = parser.parseWinningNumber(input)
        validateWinningNumbersSize(numbers)
        CommonInputValidator.validateNumbersRange(numbers)
        validateWinningNumbersDuplication(numbers)
    }

    fun validateBonusNumber(input: String, winningNumbers: List<Int>) {
        CommonInputValidator.validateNotEmpty(input)
        CommonInputValidator.validateNumber(input)
        val bonusNumber = parser.parseNumber(input)
        CommonInputValidator.validateNumbersRange(listOf(bonusNumber))
        validateDuplicationBonusNumber(bonusNumber, winningNumbers)
    }

    private fun validateDuplicationBonusNumber(
        bonusNumber: Int, winningNumbers: List<Int>
    ) {
        require(bonusNumber !in winningNumbers) { BONUS_DUPLICATION_MESSAGE }
    }

    private fun validatePositiveNumber(input: String) {
        val number = input.toInt()
        require(number > 0) { POSITIVE_NUMBER_MESSAGE }
    }

    private fun validateNumberListFormat(input: String) {
        require(input.matches(Regex(STRING_FORMAT))) {
            STRING_FORMAT_MESSAGE
        }
    }

    private fun validateWinningNumbersSize(numbers: List<Int>) {
        require(numbers.size == Constants.SIZE) { Constants.SIZE_MESSAGE }
    }

    private fun validateWinningNumbersDuplication(numbers: List<Int>) {
        require(numbers.distinct().size == numbers.size) { Constants.LOTTO_DUPLICATION_MESSAGE }
    }

    private fun validatePurchaseAmountUnit(input: String) {
        require(input.toInt() % AMOUNT_UNIT == 0) { AMOUNT_UNIT_MESSAGE }
    }

    companion object {
        private const val BONUS_DUPLICATION_MESSAGE = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."
        private const val POSITIVE_NUMBER_MESSAGE = "[ERROR] 구매 금액은 양수여야 합니다."
        private const val STRING_FORMAT = "^ *\\d+ *(?:, *\\d+ *)*$"
        private const val STRING_FORMAT_MESSAGE = "[ERROR] 입력 형식이 잘못되었습니다."
        private const val AMOUNT_UNIT_MESSAGE = "[ERROR] 구매금액은 1000원 단위만 입력해야 합니다."
        private const val AMOUNT_UNIT = 1000
    }
}
