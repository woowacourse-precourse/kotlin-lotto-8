package lotto.service

import lotto.model.LottoResult
import lotto.model.PurchaseAmount
import lotto.model.WinningLotto
import lotto.model.Lotto
import lotto.util.LottoGenerator



class LottoService(
    private val lottoGenerator: LottoGenerator
) {
    fun play(
        lottos: List<Lotto>,
        purchaseAmount: PurchaseAmount,
        winningNumbers: List<Int>,
        bonus: Int
    ): LottoResult {
        val winningLotto = WinningLotto(winningNumbers, bonus)
        val rankCount = winningLotto.match(lottos)
        return LottoResult(lottos, rankCount, purchaseAmount.value)
    }

    fun generateLottos(purchaseAmount: PurchaseAmount): List<Lotto> {
        return lottoGenerator.generate(purchaseAmount.getCount())
    }
}