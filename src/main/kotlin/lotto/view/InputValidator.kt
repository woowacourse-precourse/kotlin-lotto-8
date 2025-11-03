package lotto.view

object InputValidator {

    fun parseAmountInput(input: String): Int {
        if (input.isEmpty()) throw IllegalArgumentException("[ERROR] 값을 입력해 주세요.")
        val amount = input.toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 숫자만 입력해 주세요.")
        if (amount % 1000 != 0 || amount <= 0) throw IllegalArgumentException("[ERROR] 금액은 1000원 단위로 입력해 주세요.")
        return amount
    }

    fun parseNumberInput(input: String): Int {
        if (input.isEmpty()) throw IllegalArgumentException("[ERROR] 값을 입력해 주세요.")
        return input.toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 숫자만 입력해 주세요.")
    }

    fun parseNumbersInput(input: String): List<Int> {
        if (input.isEmpty()) throw IllegalArgumentException("[ERROR] 값을 입력해 주세요.")
        return input.split(",")
            .map { it.trim().toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 숫자만 입력해 주세요.") }
    }
}