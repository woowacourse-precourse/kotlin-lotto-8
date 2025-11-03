package lotto.validator

import lotto.util.Parser

class InputValidator(private val parser: Parser) {

    fun validatePurchaseAmount(input: String) {
        CommonInputValidator.validateNotEmpty(input)
        CommonInputValidator.validateNumber(input)
        validatePurchaseAmountUnit(input)
        validatePositiveNumber(input)
    }

    fun validateWinningNumbers(input: String) {
        val numbers = parser.parseWinningNumber(input)

        CommonInputValidator.validateNotEmpty(input)
        validateNumberListFormat(input)
        validateWinningNumbersSize(numbers)
        CommonInputValidator.validateNumbersRange(numbers)
        validateLottoNumbersDuplication(numbers)
    }

    fun validateBonusNumber(input: String, winningNumbers: List<Int>) {
        val bonusNumber = parser.parseNumber(input)

        CommonInputValidator.validateNotEmpty(input)
        CommonInputValidator.validateNumber(input)
        CommonInputValidator.validateNumbersRange(listOf(bonusNumber))
        validateDuplicationBonusNumber(bonusNumber, winningNumbers)
    }

    private fun validateDuplicationBonusNumber(
        bonusNumber: Int, winningNumbers: List<Int>
    ) {
        require(bonusNumber !in winningNumbers) { "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다." }
    }

    private fun validatePositiveNumber(input: String) {
        val number = input.toInt()
        require(number > 0) { "[ERROR] 구매 금액은 양수여야 합니다." }
    }

    private fun validateNumberListFormat(input: String) {
        require(input.matches(Regex("^ *\\d+ *(?:, *\\d+ *)*$"))) {
            "[ERROR] 입력 형식이 잘못되었습니다."
        }
    }

    private fun validateWinningNumbersSize(numbers: List<Int>) {
        require(numbers.size == 6) { "[ERROR] 당첨 번호는 6개여야 합니다." }
    }

    private fun validateLottoNumbersDuplication(numbers: List<Int>) {
        require(numbers.distinct().size == numbers.size) { "[ERROR] 로또 번호는 중복될 수 없습니다." }
    }

    private fun validatePurchaseAmountUnit(input: String) {
        require(input.toInt() % 1000 == 0) { "[ERROR] 구매금액은 1000원 단위만 입력해야 합니다." }
    }
}
