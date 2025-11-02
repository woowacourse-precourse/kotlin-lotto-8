package lotto.model

import camp.nextstep.edu.missionutils.Randoms
import lotto.Lotto


class LottoFactory {

    fun createLotto(): Lotto {
        val numbers = Randoms.pickUniqueNumbersInRange(LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER, LOTTO_NUMBER_COUNT)
        return Lotto(numbers)
    }

    fun createLottos(count: Int): List<Lotto> {
        require(count > 0) { ERROR_INVALID_COUNT }
        return List(count) { createLotto() }
    }

    companion object {
        private const val LOTTO_MIN_NUMBER = 1
        private const val LOTTO_MAX_NUMBER = 45
        private const val LOTTO_NUMBER_COUNT = 6
        private const val ERROR_INVALID_COUNT = "[ERROR] 로또 생성 개수는 0보다 커야 합니다."
    }
}

