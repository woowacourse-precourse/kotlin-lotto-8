package lotto.view

import camp.nextstep.edu.missionutils.Console

class InputView {

    fun readPrice(): Int {
        println("구입금액을 입력해 주세요.")
        val input = Console.readLine()
        return input.toIntOrNull()
            ?: throw IllegalArgumentException(ERROR_INVALID_NUMBER_FORMAT)
    }

    fun readWinningNumbers(): List<Int> {
        println("\n당첨 번호를 입력해 주세요.")
        val input = Console.readLine()
        return try {
            input.split(",").map { it.trim().toInt() }
        } catch (e: NumberFormatException) {
            throw IllegalArgumentException(ERROR_INVALID_WINNING_NUMBER_FORMAT)
        }
    }

    fun readBonusNumber(): Int {
        println("\n보너스 번호를 입력해 주세요.")
        val input = Console.readLine()
        return input.toIntOrNull()
            ?: throw IllegalArgumentException(ERROR_INVALID_BONUS_NUMBER_FORMAT)
    }

    companion object {
        private const val ERROR_INVALID_NUMBER_FORMAT = "[ERROR] 구입 금액은 숫자여야 합니다."
        private const val ERROR_INVALID_WINNING_NUMBER_FORMAT = "[ERROR] 당첨 번호는 숫자여야 합니다."
        private const val ERROR_INVALID_BONUS_NUMBER_FORMAT = "[ERROR] 보너스 번호는 숫자여야 합니다."
    }
}
