package lotto.viewmodel

import lotto.domain.Lotto
import lotto.domain.WinningLotto

class LottoViewModel {
    var purchaseAmount: Int = 0
        private set

    var lottos: List<Lotto> = emptyList()
        private set

    lateinit var winningLotto: WinningLotto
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
}
