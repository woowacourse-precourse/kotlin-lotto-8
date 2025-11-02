package lotto.viewmodel

import lotto.Lotto
import lotto.model.*

class LottoViewModel {
    private val lottoFactory = LottoFactory()
    private var lottos: List<Lotto> = emptyList()

    fun purchaseLottos(price: Int): Int {
        validatePrice(price)
        val count = price / LOTTO_PRICE
        lottos = lottoFactory.createLottos(count)
        return count
    }

    private fun validatePrice(price: Int) {
        require(price > 0) { ERROR_INVALID_PRICE }
        require(price % LOTTO_PRICE == 0) { ERROR_INVALID_PRICE_MULTIPLE  }
    }

    fun checkWinning(winningNumbers: List<Int>, bonusNumber: Int): LottoResult {
        val winning = WinningNumbers(winningNumbers, bonusNumber)
        val ranks = lottos.map { lotto -> winning.match(lotto) }
        return LottoResult(ranks)
    }

    fun getLottos(): List<Lotto> {
        return lottos
    }

    companion object {
        private const val LOTTO_PRICE = 1000
        private const val ERROR_INVALID_PRICE = "[ERROR] 구입 금액은 0보다 커야 합니다."
        private const val ERROR_INVALID_PRICE_MULTIPLE = "[ERROR] 구입 금액은 1,000원 단위여야 합니다."
    }
}
