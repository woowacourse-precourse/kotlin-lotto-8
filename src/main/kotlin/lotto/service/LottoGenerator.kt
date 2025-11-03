package lotto.service

import camp.nextstep.edu.missionutils.Randoms
import lotto.constant.LottoConstants
import lotto.domain.Lotto

object LottoGenerator {
    fun generate(): Lotto {
        val numbers = Randoms.pickUniqueNumbersInRange(
            LottoConstants.MIN_LOTTO_NUMBER,
            LottoConstants.MAX_LOTTO_NUMBER,
            LottoConstants.LOTTO_NUMBER_COUNT
        )
        return Lotto(numbers)
    }

    fun generateMultiple(count: Int): List<Lotto> {
        return List(count) { generate() }
    }
}