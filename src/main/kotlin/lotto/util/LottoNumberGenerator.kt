package lotto.util

import camp.nextstep.edu.missionutils.Randoms
import lotto.domain.Lotto

class LottoNumberGenerator : LottoGenerator {
    override fun generate(count: Int): List<Lotto> {
        return (1..count).map { Lotto(generateOne()) }
    }

    override fun generateOne(): List<Int> {
        val numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6)
        return numbers.sorted()

    }

}