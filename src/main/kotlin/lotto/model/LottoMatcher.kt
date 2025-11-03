package lotto.model

class LottoMatcher(
    winningNumbers: IntArray,
    private val bonusNumber: Int,
) {
    private val winningSet: Set<Int> = winningNumbers.toSet()

    fun determinePlace(lotto: Lotto): LottoResult {
        val matchCount = lotto.countMatchingNumbers(winningSet)
        val hasBonus = lotto.hasNumber(bonusNumber)

        return LottoResult.of(matchCount, hasBonus)
    }
}
