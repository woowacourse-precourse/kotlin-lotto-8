package lotto.model

import lotto.util.Constants.LOTTO_PRICE
import lotto.util.ErrorMessages.ERROR_PURCHASE_MINIMUM
import lotto.util.ErrorMessages.ERROR_PURCHASE_UNIT

object LottoMachine {
    fun purchase(purchaseAmount: Int): List<Lotto> {
        check(purchaseAmount >= LOTTO_PRICE) { ERROR_PURCHASE_MINIMUM }
        check(purchaseAmount % LOTTO_PRICE == 0) { ERROR_PURCHASE_UNIT }

        return List(purchaseAmount / LOTTO_PRICE) { generateLotto() }
    }

    private fun generateLotto(): Lotto = Lotto(RandomNumberGenerator.generateNumbers().toIntArray())
}
