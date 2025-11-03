package lotto.util

import camp.nextstep.edu.missionutils.Randoms
import lotto.model.Lotto

class LottoNumberGenerator : LottoGenerator {
    override fun generate(count: Int): List<Lotto> {
        return (Constants.MIN..count).map { Lotto(generateOne()) }
    }

    override fun generateOne(): List<Int> {
        val numbers = Randoms.pickUniqueNumbersInRange(Constants.MIN, Constants.MAX, Constants.SIZE)
        return numbers
    }
}