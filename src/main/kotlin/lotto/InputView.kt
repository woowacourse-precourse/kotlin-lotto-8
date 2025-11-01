package lotto

import camp.nextstep.edu.missionutils.Console

object InputView {
    fun readPurchaseAmount(): Int {
        println("구입금액을 입력해 주세요.")
        return readIntInput()
    }

    fun readWinningNumbers(): List<Int> {
        println("\n당첨 번호를 입력해 주세요.")
        return readNumberListInput()
    }

    fun readBonusNumber(): Int {
        println("\n보너스 번호를 입력해 주세요.")
        return readIntInput()
    }

    private fun readIntInput(): Int {
        val input = Console.readLine()
        return input.toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.")
    }

    private fun readNumberListInput(): List<Int> {
        val input = Console.readLine()
        return parseNumbers(input)
    }

    private fun parseNumbers(input: String): List<Int> {
        return input.split(",")
            .map { it.trim().toIntOrNull() ?: throw IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.") }
    }
}
