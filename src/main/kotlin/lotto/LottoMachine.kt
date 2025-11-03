package lotto

import camp.nextstep.edu.missionutils.Randoms

class LottoMachine {
    fun generateLottos(count: Int): List<Lotto> =
        (1..count).map { generateLotto() }

    private fun generateLotto(): Lotto {
        val numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6)
        return Lotto(numbers)
    }
}