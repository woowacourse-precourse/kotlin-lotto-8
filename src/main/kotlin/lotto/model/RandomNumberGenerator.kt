package lotto.model

import camp.nextstep.edu.missionutils.Randoms
import lotto.util.Constants.LOTTO_NUMBER_COUNT
import lotto.util.Constants.MAX_LOTTO_NUMBER
import lotto.util.Constants.MIN_LOTTO_NUMBER

object RandomNumberGenerator : NumberGenerator {
    override fun generateNumbers(): List<Int> =
        Randoms.pickUniqueNumbersInRange(MIN_LOTTO_NUMBER, MAX_LOTTO_NUMBER, LOTTO_NUMBER_COUNT)
}
