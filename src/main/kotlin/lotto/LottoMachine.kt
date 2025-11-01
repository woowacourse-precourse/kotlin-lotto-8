package lotto

import camp.nextstep.edu.missionutils.Randoms

class LottoMachine {
    fun purchase(amount: Int): List<Lotto> {
        validateAmount(amount)
        val count = amount / LOTTO_PRICE
        return List(count) { generateLotto() }
    }

    private fun generateLotto(): Lotto {
        val numbers = Randoms.pickUniqueNumbersInRange(
            LOTTO_MIN_NUMBER,
            LOTTO_MAX_NUMBER,
            LOTTO_NUMBER_COUNT
        )
        return Lotto(numbers)
    }

    private fun validateAmount(amount: Int) {
        require(amount > 0) { "[ERROR] 구입 금액은 0보다 커야 합니다." }
        require(amount % LOTTO_PRICE == 0) { "[ERROR] 구입 금액은 ${LOTTO_PRICE}원 단위여야 합니다." }
    }

    companion object {
        private const val LOTTO_PRICE = 1000
        private const val LOTTO_MIN_NUMBER = 1
        private const val LOTTO_MAX_NUMBER = 45
        private const val LOTTO_NUMBER_COUNT = 6
    }
}
