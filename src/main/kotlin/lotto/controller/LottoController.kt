package lotto.controller

import lotto.domain.lotto.LottoNumberGenerator
import lotto.domain.Price
import lotto.domain.RandomNumberProvider
import lotto.domain.dto.LottoResultDto
import lotto.service.LottoService
import lotto.view.InputView
import lotto.view.OutputView



class LottoController(
    private val inputView: InputView,
    private val outputView: OutputView,
) {
    fun run() {
        val price = readPriceValid()

        val lottoService = LottoService(price, LottoNumberGenerator(RandomNumberProvider))

        val purchaseLottoTickets = lottoService.purchaseLottoTickets()

        outputView.printProductAmountPrompt(purchaseLottoTickets)

        readValid(lottoService)

        val circulateLottoResult = lottoService.evaluateResults()

        winnerState(circulateLottoResult)

    }

    private fun readValid(lottoService: LottoService) {
        readWinnerNumbersValid(lottoService)

        readBonusNumberValid(lottoService)
    }

    private fun readPriceValid(): Price {
        while (true) {
            outputView.printPurchaseAmountPrompt()
            val rawPrice = inputView.inputReadLine()
            try {
                return Price.parse(rawPrice)
            } catch (e: IllegalArgumentException) {
                println(e.message)
                println()
            } catch (e: IllegalStateException) {
                println(e.message)
                println()
            }
        }
    }

    private fun readWinnerNumbersValid(lottoService: LottoService) {
        while (true) {
            outputView.printWinningNumbers()
            val rawWinnerNumbers = inputView.inputReadLine()
            try {
                lottoService.pickWinnerNumbers(rawWinnerNumbers)
                return
            } catch (e: IllegalArgumentException) {
                println(e.message)
            } catch (e: IllegalStateException) {
                println(e.message)
            }
        }
    }

    private fun readBonusNumberValid(lottoService: LottoService) {
        while (true) {
            outputView.printBonusNumber()
            val rawBonusNumber = inputView.inputReadLine()
            try {
                lottoService.pickBonusNumber(rawBonusNumber)
                return
            } catch (e: IllegalArgumentException) {
                println(e.message)
            } catch (e: IllegalStateException) {
                println(e.message)
            }
        }
    }

    private fun winnerState(circulateLottoResult: LottoResultDto) {
        outputView.printWinningStatsSection()
        outputView.printWinnerSection(circulateLottoResult)
    }

}

