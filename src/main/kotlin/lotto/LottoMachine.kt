package lotto

import camp.nextstep.edu.missionutils.Randoms

class LottoMachine {
    fun purchaseLottos(amount: Int): List<Lotto> {
        validateAmount(amount)
        val count = amount / LOTTO_PRICE
        return List(count) { generateLotto() }
    }

    private fun validateAmount(amount: Int) {
        require(amount > 0) { "[ERROR] 구입 금액은 양수여야 합니다." }
        require(amount % LOTTO_PRICE == 0) { "[ERROR] 구입 금액은 ${LOTTO_PRICE}원 단위여야 합니다." }
    }

    private fun generateLotto(): Lotto {
        val numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE)
        return Lotto(numbers)
    }

    companion object {
        private const val LOTTO_PRICE = 1000
        private const val MIN_NUMBER = 1
        private const val MAX_NUMBER = 45
        private const val LOTTO_SIZE = 6
    }
}
