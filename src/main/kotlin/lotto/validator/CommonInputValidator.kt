package lotto.validator

import lotto.util.Constants

object CommonInputValidator {
    fun validateNotEmpty(input: String) {
        require(input.isNotBlank()) { NOT_EMPTY_MESSAGE }
    }

    fun validateNumber(input: String) {
        require(input.toIntOrNull() != null) { NUMBER_MESSAGE }
    }

    fun validateNumbersRange(numbers: List<Int>) {
        require(numbers.all { it in Constants.MIN..Constants.MAX }) { Constants.LOTTO_RANGE_MESSAGE }
    }

    private const val NOT_EMPTY_MESSAGE = "[ERROR] 입력이 비어 있을 수 없습니다."
    private const val NUMBER_MESSAGE = "[ERROR] 숫자만 입력되어야 합니다."
}