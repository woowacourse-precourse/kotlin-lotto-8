package lotto.view

import camp.nextstep.edu.missionutils.Console
import lotto.util.InputValidator

object InputView {
    fun readPriceInput(): Int {
        val price = Console.readLine()
        return InputValidator.validatePriceInput(price)
    }

    fun readWinningNumberInput(): List<Int> {
        val winningNumber = Console.readLine()
        return InputValidator.validateWinningNumberInput(winningNumber)
    }

    fun readBonusNumberInput(winningNumber: List<Int>): Int {
        val bonusNumber = Console.readLine()
        return InputValidator.validateBonusNumberInput(bonusNumber, winningNumber)
    }
}