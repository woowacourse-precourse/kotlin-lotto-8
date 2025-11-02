package lotto.controller

import lotto.domain.lotto.LottoNumberGenerator
import lotto.domain.Price
import lotto.service.LottoService
import lotto.view.InputView
import lotto.view.OutputView



class LottoController(
    private val inputView: InputView,
    private val outputView: OutputView,
) {
    fun run() {
        outputView.printPurchaseAmountPrompt()
        val price = Price.parse(inputView.inputReadLine())

        val lottoService = LottoService(price, LottoNumberGenerator)
        val purchaseLottoTickets = lottoService.purchaseLottoTickets()
        outputView.printProductAmountPrompt(purchaseLottoTickets)


        outputView.printWinningNumbers()
        lottoService.pickWinnerNumbers(inputView.inputReadLine())

        outputView.printBonusNumber()
        lottoService.pickBonusNumber(inputView.inputReadLine())

        val circulateLottoResult = lottoService.evaluateResults()
        outputView.printWinningStatsSection()
        outputView.printWinnerSection(circulateLottoResult)

    }

}

