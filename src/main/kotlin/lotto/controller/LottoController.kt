package lotto.controller

import lotto.constant.LottoConstants
import lotto.domain.Lotto
import lotto.service.LottoGenerator
import lotto.service.LottoStatistics
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {
    fun run() {
        val purchaseAmount = InputView.readPurchaseAmount()
        val lottos = purchaseLottos(purchaseAmount)

        OutputView.printPurchaseResult(lottos)

        val winningNumbers = InputView.readWinningNumbers()
        val bonusNumber = InputView.readBonusNumber(winningNumbers)

        val statistics = LottoStatistics(lottos, winningNumbers, bonusNumber)
        OutputView.printStatistics(statistics, purchaseAmount)
    }

    private fun purchaseLottos(amount: Int): List<Lotto> {
        val count = amount / LottoConstants.LOTTO_PRICE
        return LottoGenerator.generateMultiple(count)
    }
}