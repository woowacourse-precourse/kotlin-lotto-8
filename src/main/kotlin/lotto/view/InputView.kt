package lotto.view

import camp.nextstep.edu.missionutils.Console
import lotto.port.InputPort

object InputView : InputPort {
    override fun readPurchaseAmountInput(): String {
        return Console.readLine()
    }

    override fun readWinningNumbersInput(): String {
        return Console.readLine()
    }

    override fun readBonusNumberInput(): String {
        return Console.readLine()
    }
}