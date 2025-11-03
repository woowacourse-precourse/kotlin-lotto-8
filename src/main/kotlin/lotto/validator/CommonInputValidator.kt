package lotto.validator

object CommonInputValidator {
    fun validateNotEmpty(input: String) {
        require(input.isNotBlank()) { "[ERROR] 입력이 비어 있을 수 없습니다." }
    }

    fun validateNumber(input: String) {
        require(input.toIntOrNull() != null) { "[ERROR] 숫자만 입력되어야 합니다." }
    }

    fun validateNumbersRange(numbers: List<Int>) {
        require(numbers.all { it in 1..45 }) { "[ERROR] 로또 번호는 1~45 범위 안에 있어야 합니다." }
    }
}