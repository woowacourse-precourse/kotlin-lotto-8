package lotto.model

import lotto.util.Constants.MAX_LOTTO_NUMBER
import lotto.util.Constants.MIN_LOTTO_NUMBER
import lotto.util.ErrorMessages.ERROR_BONUS_DUPLICATE_WINNING
import lotto.util.ErrorMessages.ERROR_BONUS_RANGE

class LottoMatcher(
    winningNumbers: IntArray,
    private val bonusNumber: Int,
) {
    private val winningSet: Set<Int> = winningNumbers.toSet()

    init {
        check(bonusNumber in MIN_LOTTO_NUMBER..MAX_LOTTO_NUMBER) { ERROR_BONUS_RANGE }
        check(bonusNumber !in winningSet) { ERROR_BONUS_DUPLICATE_WINNING }
    }

    fun determinePlace(lotto: Lotto): LottoResult {
        val matchCount = lotto.countMatchingNumbers(winningSet)
        val hasBonus = lotto.hasNumber(bonusNumber)

        return LottoResult.of(matchCount, hasBonus)
    }
}
