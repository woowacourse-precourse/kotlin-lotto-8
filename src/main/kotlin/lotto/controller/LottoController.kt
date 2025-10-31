package lotto.controller

import lotto.domain.lotto.LottoTicketGenerator
import lotto.domain.Price
import lotto.domain.RandomNumberProvider
import lotto.view.InputView
import lotto.view.OutputView


class LottoController {

    fun run() {
        OutputView.printPurchaseAmountPrompt()
        val inputPrice = InputView.inputReadLine()
        val price = Price.parse(inputPrice)
        val numberProvider = LottoTicketGenerator.generateTickets(price, RandomNumberProvider)
        OutputView.printProductAmountPrompt(numberProvider)

    }

}