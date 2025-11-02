package lotto

import camp.nextstep.edu.missionutils.Randoms

object LottoGenerator {
    fun generate(count: Int): List<Lotto> =
        List(count) { generateOne() }

    private fun generateOne(): Lotto =
        Lotto(
            Randoms.pickUniqueNumbersInRange(
                Lotto.MIN_NUMBER,
                Lotto.MAX_NUMBER,
                Lotto.NUMBER_COUNT
            )
        )
}