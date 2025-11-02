package lotto.controller

import lotto.Lotto
import lotto.model.LottoCalculator
import lotto.model.LottoGenerator
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {
    fun run() {
        val count = getPriceInput()
        val lottos = purchaseLottos(count)
        OutputView.printPurchasedLottos(lottos)
        val winningNumber = getWinningNumber()
        val bonusNumber = getBonusNumber(winningNumber)

        val calculator = LottoCalculator(lottos, winningNumber, bonusNumber)
        val winningResult = calculator.calculate()
        OutputView.printMatchResult(winningResult)
        OutputView.printRateOfReturn(calculator.calculateRateOfReturn(winningResult, count * 1000))
    }

    fun getPriceInput(): Int {
        OutputView.printPriceInputMessage()
        while (true) {
            try {
                val price = InputView.readPriceInput()
                return price / 1000
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    fun purchaseLottos(count: Int): List<Lotto> {
        return List(count) { LottoGenerator.generate() }
    }

    fun getWinningNumber(): List<Int> {
        OutputView.printWinningNumberInputMessage()
        while (true) {
            try {
                return InputView.readWinningNumberInput()
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    fun getBonusNumber(winningNumber: List<Int>): Int {
        OutputView.printBonusNumberInputMessage()
        while (true) {
            try {
                return InputView.readBonusNumberInput(winningNumber)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}