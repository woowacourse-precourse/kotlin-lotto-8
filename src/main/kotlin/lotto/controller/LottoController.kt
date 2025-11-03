package lotto.controller

import lotto.model.Lotto
import lotto.model.LottoRank
import lotto.model.LottoResult
import lotto.model.PurchaseAmount
import lotto.port.OutputPort
import lotto.service.InputService
import lotto.service.LottoService
import lotto.view.OutputMessage

class LottoController(
    private val inputService: InputService,
    private val lottoService: LottoService,
    private val outputPort: OutputPort
) {
    fun run() {
        val purchaseAmount = getPurchaseAmountInput()
        val lottos = generateAndDisplayLottos(purchaseAmount)
        val winningNumbers = getWinningNumbersInput()
        val bonusNumber = getBonusNumberInput(winningNumbers)
        val result = lottoService.play(lottos, purchaseAmount, winningNumbers, bonusNumber)
        displayLottoResults(result)
    }

    private fun getPurchaseAmountInput(): PurchaseAmount {
        outputPort.printMessage(OutputMessage.PURCHASE_AMOUNT)
        return inputService.getPurchaseAmount()
    }

    private fun generateAndDisplayLottos(purchaseAmount: PurchaseAmount): List<Lotto> {
        val lottos = lottoService.generateLottos(purchaseAmount)
        outputPort.printMessage("")
        outputPort.printPurchaseQuantity(purchaseAmount.getCount())
        outputPort.printLottoNumbers(lottos)
        return lottos
    }

    private fun getWinningNumbersInput(): List<Int> {
        outputPort.printMessage("")
        outputPort.printMessage(OutputMessage.WINNING_NUMBER)
        return inputService.getWinningNumbers()
    }

    private fun getBonusNumberInput(winningNumbers: List<Int>): Int {
        outputPort.printMessage("")
        outputPort.printMessage(OutputMessage.BONUS_NUMBER)
        return inputService.getBonusNumber(winningNumbers)
    }

    private fun displayLottoResults(result: LottoResult) {
        outputPort.printMessage("")
        outputPort.printMessage(OutputMessage.STATISTICS)
        outputPort.printMessage(OutputMessage.DASH)

        outputPort.printRank(result.toRankStatistics())
        outputPort.printProfitRate(result.profitRate)
    }
}
