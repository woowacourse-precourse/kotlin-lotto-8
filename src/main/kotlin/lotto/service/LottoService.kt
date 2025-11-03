package lotto.service

import camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange
import lotto.domain.Lotto
import lotto.domain.LottoResult
import lotto.domain.WinningLotto

class LottoService {
    companion object {
        private const val LOTTO_PRICE = 1000
        private const val LOTTO_START_NUMBER = 1
        private const val LOTTO_END_NUMBER = 45
        private const val LOTTO_PICK_COUNT = 6
    }

    fun buyLotto(amount: Int): List<Lotto> {
        val count = amount / LOTTO_PRICE
        return List(count) {
            Lotto(
                pickUniqueNumbersInRange(
                    LOTTO_START_NUMBER,
                    LOTTO_END_NUMBER,
                    LOTTO_PICK_COUNT
                ).sorted()
            )
        }
    }

    fun calLottoNumbers(lotto: List<Lotto>, winningLotto: WinningLotto): LottoResult {
        val resultMap = lotto
            .map { winningLotto.calRank(it) }
            .groupingBy { it }
            .eachCount()
        return LottoResult(resultMap, lotto.size)
    }
}