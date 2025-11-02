package lotto.service

import lotto.domain.LottoResult
import lotto.domain.PurchaseAmount
import lotto.domain.WinningLotto
import lotto.domain.Lotto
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