package lotto.domain

import camp.nextstep.edu.missionutils.Randoms
import lotto.domain.model.Lotto

object LottoMachine {
    private const val LOTTO_PRICE = 1000
    private const val LOTTO_NUMBER_MIN = 1
    private const val LOTTO_NUMBER_MAX = 45
    private const val LOTTO_NUMBERS_COUNT = 6

    fun generateLottos(purchaseAmount: Int): List<Lotto> {
        val lottoCount = purchaseAmount / LOTTO_PRICE
        return List(lottoCount) { generateSingleLotto() }
    }

    private fun generateSingleLotto(): Lotto {
        val numbers = Randoms.pickUniqueNumbersInRange(
            LOTTO_NUMBER_MIN,
            LOTTO_NUMBER_MAX,
            LOTTO_NUMBERS_COUNT
        ).sorted()
        return Lotto(numbers)
    }
}
