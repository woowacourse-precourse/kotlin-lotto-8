package lotto.controller

import lotto.view.InputView
import lotto.view.InputView.inputReadLine
import lotto.view.OutputView
import lotto.view.OutputView.printPurchaseAmountPrompt

class LottoController {

    fun run() {
        printPurchaseAmountPrompt()
        inputReadLine()
    }
}