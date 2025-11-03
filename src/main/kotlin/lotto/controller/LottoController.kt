package lotto.controller

import lotto.dto.StatisticsRow
import lotto.model.LottoMachine
import lotto.model.LottoMatcher
import lotto.model.LottoResult
import lotto.model.LottoStatistics
import lotto.util.ErrorMessages.UNKNOWN_ERROR
import lotto.util.InputValidator.validateBonusNumber
import lotto.util.InputValidator.validatePurchaseAmount
import lotto.util.InputValidator.validateWinningNumbers
import lotto.view.ConsoleView
import lotto.view.View

class LottoController(
    private val view: View = ConsoleView(),
) {
    fun run() {
        val purchaseAmount = getValidPurchaseAmount()

        val lottos = LottoMachine.purchase(purchaseAmount)
        val sortedLottos = lottos.map { it.getSortedNumbers() }

        view.printLottoCount(lottos.size)
        view.printLottos(sortedLottos)

        val winningNumbers = getWinningNumbers()
        val bonusNumber = getBonusNumber(winningNumbers)

        val lottoMatcher = LottoMatcher(winningNumbers, bonusNumber)
        val statistics = LottoStatistics.calculatePrize(lottos, lottoMatcher)

        val statisticsRows = createStatisticsRows(statistics)
        view.printStatistics(statisticsRows)

        val totalPrize = LottoStatistics.calculateTotalPrize(statistics)
        val returnRate = LottoStatistics.calculateReturnRate(totalPrize, purchaseAmount)

        view.printReturnRate(returnRate)
    }

    private fun getValidPurchaseAmount(): Int {
        while (true) {
            try {
                return validatePurchaseAmount(view.readPurchaseAmount())
            } catch (e: IllegalArgumentException) {
                view.printError(e.message ?: UNKNOWN_ERROR)
            }
        }
    }

    private fun getWinningNumbers(): IntArray {
        while (true) {
            try {
                return validateWinningNumbers(view.readWinningNumbers())
            } catch (e: IllegalArgumentException) {
                view.printError(e.message ?: UNKNOWN_ERROR)
            }
        }
    }

    private fun getBonusNumber(winningNumbers: IntArray): Int {
        while (true) {
            try {
                return validateBonusNumber(view.readBonusNumber(), winningNumbers)
            } catch (e: IllegalArgumentException) {
                view.printError(e.message ?: UNKNOWN_ERROR)
            }
        }
    }

    private fun createStatisticsRows(statistics: Map<LottoResult, Int>): List<StatisticsRow> {
        val ranksToPrint = LottoResult.entries
            .filter { it != LottoResult.MISS }
            .sortedBy { it.prize }

        return ranksToPrint.map { rank ->
            val count = statistics.getOrDefault(rank, 0)

            StatisticsRow(rank.description, rank.prize, count)
        }
    }
}
