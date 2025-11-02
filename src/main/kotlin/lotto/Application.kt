package lotto

import lotto.controller.LottoController
import lotto.view.InputView
import lotto.view.OutputView

fun main() {
    try {
        LottoController(InputView, OutputView).run()
    } catch (e: IllegalArgumentException) {
        println(e.message)
    }
}

