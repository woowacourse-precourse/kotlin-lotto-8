package lotto.domain

import camp.nextstep.edu.missionutils.Randoms
import lotto.domain.lotto.LottoText

object RandomNumberProvider : NumbersProvider {
    override fun generateNumber(): MutableList<Int> {
        return Randoms.pickUniqueNumbersInRange(LottoText.MIN, LottoText.MAX, LottoText.COUNT)
    }
}