package lotto

import camp.nextstep.edu.missionutils.Randoms
import lotto.Lotto.Companion.LOTTO_SIZE
import lotto.Lotto.Companion.MAX_NUMBER
import lotto.Lotto.Companion.MIN_NUMBER

object LottoPublisher {
    fun publish(lottoCount: Int): List<Lotto> {
        return List(lottoCount) {
            createLotto()
        }
    }

    private fun createLotto(): Lotto {
        return Lotto(
            Randoms.pickUniqueNumbersInRange(
            MIN_NUMBER,
            MAX_NUMBER,
            LOTTO_SIZE
            )
        )
    }
}