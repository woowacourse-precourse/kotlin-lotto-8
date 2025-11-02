package lotto.validator

class InputValidator {
    fun validatePurchaseAmount(input: String) {
        CommonInputValidator.validateNotEmpty(input)
        CommonInputValidator.validateNumber(input)
        validatePurchaseAmountUnit(input)
        validatePositiveNumber(input)
    }

    fun validateWinningNumbers(input: String) {
        CommonInputValidator.validateNotEmpty(input)
        CommonInputValidator.validateNumberRange(input)
        validateNumberListFormat(input)
        validateDuplicationWithWinning(input)
    }

    fun validateBonusNumber(input: String, winningNumbers: List<Int>) {
        CommonInputValidator.validateNotEmpty(input)
        CommonInputValidator.validateNumber(input)
        CommonInputValidator.validateNumberRange(input)
        validateDuplicationBonusNumber(input, winningNumbers)
    }

    private fun validateDuplicationBonusNumber(
        input: String, winningNumber: List<Int>
    ) {
        val number = input.toInt()
        require(number !in winningNumber) { "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다." }
    }

    private fun validatePositiveNumber(input: String) {
        val number = input.toInt()
        require(number > 0) { "[ERROR] 구매 금액은 양수여야 합니다." }
    }

    private fun validateNumberListFormat(input: String) {
        require(input.matches(Regex("^\\d+(,\\d+)*$"))) {
            "[ERROR] 입력 형식이 잘못되었습니다."
        }
    }

    private fun validateDuplicationWithWinning(input: String) {
        val number = input.split(",").map { it.toInt() }
        val distinctNumber = number.distinct()

        require(distinctNumber.size == 6) { "[ERROR] 당첨 번호는 중복 될 수 없습니다." }
    }

    private fun validatePurchaseAmountUnit(input: String) {
        require(input.toInt() % 1000 == 0) { "[ERROR] 구매금액은 1000원 단위만 입력해야 합니다." }
    }
}