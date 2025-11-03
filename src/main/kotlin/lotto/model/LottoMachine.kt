package lotto.model

import lotto.util.Constants.LOTTO_PRICE

object LottoMachine {
    fun purchase(purchaseAmount: Int): List<Lotto> = List(purchaseAmount / LOTTO_PRICE) { generateLotto() }

    private fun generateLotto(): Lotto = Lotto(RandomNumberGenerator.generateNumbers().toIntArray())
}
