package lotto.view

import camp.nextstep.edu.missionutils.Console
import lotto.validator.InputValidator

object InputView {
    fun readPurchaseAmount(): Int {
        println("구입금액을 입력해 주세요.")
        return retryOnException {
            val input = Console.readLine()
            InputValidator.validatePurchaseAmount(input)
        }
    }

    fun readWinningNumbers(): List<Int> {
        println()
        println("당첨 번호를 입력해 주세요.")
        return retryOnException {
            val input = Console.readLine()
            InputValidator.validateWinningNumbers(input)
        }
    }

    fun readBonusNumber(winningNumbers: List<Int>): Int {
        println()
        println("보너스 번호를 입력해 주세요.")
        return retryOnException {
            val input = Console.readLine()
            InputValidator.validateBonusNumber(input, winningNumbers)
        }
    }

    private fun <T> retryOnException(block: () -> T): T {
        while (true) {
            try {
                return block()
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}