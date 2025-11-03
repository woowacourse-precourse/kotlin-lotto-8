package lotto

import lotto.domain.LottoMachine
import lotto.domain.validator.PurchaseAmountValidator
import lotto.domain.validator.BonusNumberValidator
import lotto.domain.model.LottoRank
import lotto.domain.model.LottoResult
import lotto.domain.model.WinningLotto
import lotto.domain.validator.WinningNumberValidator
import lotto.view.InputView
import lotto.view.OutputView
import lotto.viewmodel.LottoViewModel

class LottoGame {
    private val lottoViewModel = LottoViewModel()

    fun run() {
        getPurchaseAmount()
        generateLottos()
        OutputView.printLottos(lottoViewModel.lottos)
        val winningNumbers = getWinningNumbers()
        getBonusNumber(winningNumbers)
        calculateResults()
        OutputView.printWinningResult(lottoViewModel.lottoResult)
        val profitRate = lottoViewModel.lottoResult.calculateProfitRate(lottoViewModel.purchaseAmount)
        OutputView.printProfitRate(profitRate)
    }

    private fun getPurchaseAmount() {
        while (true) {
            try {
                val input = InputView.readPurchaseAmount()
                val amount = PurchaseAmountValidator.validate(input)
                lottoViewModel.setPurchaseAmount(amount)
                break
            } catch (e: IllegalArgumentException) {
                OutputView.printErrorMessage(e.message ?: "알 수 없는 에러가 발생했습니다.")
            }
        }
    }

    private fun generateLottos() {
        val lottos = LottoMachine.generateLottos(lottoViewModel.purchaseAmount)
        lottoViewModel.setLottos(lottos)
    }

    private fun getWinningNumbers(): List<Int> {
        while (true) {
            try {
                val input = InputView.readWinningNumbers()
                return WinningNumberValidator.validate(input)
            } catch (e: IllegalArgumentException) {
                OutputView.printErrorMessage(e.message ?: "알 수 없는 에러가 발생했습니다.")
            }
        }
    }

    private fun getBonusNumber(winningNumbers: List<Int>) {
        while (true) {
            try {
                val input = InputView.readBonusNumber()
                val bonusNumber = BonusNumberValidator.validate(input, winningNumbers)
                lottoViewModel.setWinningLotto(WinningLotto(winningNumbers, bonusNumber))
                break
            } catch (e: IllegalArgumentException) {
                OutputView.printErrorMessage(e.message ?: "알 수 없는 에러가 발생했습니다.")
            }
        }
    }

    private fun calculateResults() {
        val rankCounts = mutableMapOf<LottoRank, Int>()
        for (lotto in lottoViewModel.lottos) {
            val matchCount = lotto.countMatchingNumbers(lottoViewModel.winningLotto.numbers)
            val bonusMatch = lotto.containsNumber(lottoViewModel.winningLotto.bonusNumber)
            val rank = LottoRank.valueOf(matchCount, bonusMatch)
            rankCounts[rank] = rankCounts.getOrDefault(rank, 0) + 1
        }
        lottoViewModel.setLottoResult(LottoResult(rankCounts))
    }
}
