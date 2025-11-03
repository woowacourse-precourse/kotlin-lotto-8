package lotto.viewmodel

import lotto.domain.model.Lotto
import lotto.domain.model.LottoResult
import lotto.domain.model.WinningLotto

class LottoViewModel {
    var purchaseAmount: Int = 0
        private set

    var lottos: List<Lotto> = emptyList()
        private set

    lateinit var winningLotto: WinningLotto
        private set

    lateinit var lottoResult: LottoResult
        private set

    fun setPurchaseAmount(amount: Int) {
        purchaseAmount = amount
    }

    fun setLottos(lottoList: List<Lotto>) {
        lottos = lottoList
    }

    fun setWinningLotto(winningLotto: WinningLotto) {
        this.winningLotto = winningLotto
    }

    fun setLottoResult(lottoResult: LottoResult) {
        this.lottoResult = lottoResult
    }
}
