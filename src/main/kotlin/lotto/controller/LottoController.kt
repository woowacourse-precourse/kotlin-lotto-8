package lotto.controller

import lotto.domain.LottoRank
import lotto.port.OutputPort
import lotto.service.InputService
import lotto.service.LottoService
import lotto.util.OutputMessage

class LottoController(
    private val inputService: InputService,
    private val lottoService: LottoService,
    private val outputPort: OutputPort
) {
    fun run() {
        outputPort.printMessage(OutputMessage.PURCHASE_AMOUNT)
        val purchaseAmount = inputService.getPurchaseAmount()
        val count = purchaseAmount.getCount()

        val lottos = lottoService.generateLottos(purchaseAmount)
        outputPort.printMessage("")
        outputPort.printPurchaseQuantity(count)
        outputPort.printLottoNumbers(lottos)

        outputPort.printMessage("")
        outputPort.printMessage(OutputMessage.WINNING_NUMBER)
        val winningNumbers = inputService.getWinningNumbers()

        outputPort.printMessage("")
        outputPort.printMessage(OutputMessage.BONUS_NUMBER)
        val bonusNumber = inputService.getBonusNumber(winningNumbers)

        val result = lottoService.play(lottos, purchaseAmount, winningNumbers, bonusNumber)

        outputPort.printMessage("")
        outputPort.printMessage(OutputMessage.STATISTICS)
        outputPort.printMessage(OutputMessage.DASH)

        val rankStatistics = LottoRank.values()
            .filter { it != LottoRank.NONE }
            .map { rank ->
                val count = result.rankCount.getOrDefault(rank, 0)
                rank.description to count
            }
        outputPort.printRank(rankStatistics)

        outputPort.printProfitRate(result.profitRate)
    }
}