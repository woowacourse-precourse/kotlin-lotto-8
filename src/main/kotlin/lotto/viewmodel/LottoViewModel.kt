package lotto.viewmodel

import lotto.Lotto

class LottoViewModel {
    var purchaseAmount: Int = 0
        private set

    var lottos: List<Lotto> = emptyList()
        private set

    fun setPurchaseAmount(amount: Int) {
        purchaseAmount = amount
    }

    fun setLottos(lottoList: List<Lotto>) {
        lottos = lottoList
    }
}
