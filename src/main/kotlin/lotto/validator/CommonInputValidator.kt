package lotto.validator

object CommonInputValidator {
    fun validateNotEmpty(input: String) {
        require(input.isNotBlank()) { "[ERROR] 입력이 비어 있을 수 없습니다." }
    }

    fun validateNumber(input: String) {
        require(input.toIntOrNull() != null) { "[ERROR] 숫자만 입력되어야 합니다." }
    }

    fun validateNumberRange(input: String) {
        val number = input.split(",")
        val result = number.map { it.toInt() }
        // TODO 파싱?인가?
        require(result.all { it in 1..45 }) { "[ERROR] 숫자는 1~45 범위 안에 있어야 합니다." }
    }
}