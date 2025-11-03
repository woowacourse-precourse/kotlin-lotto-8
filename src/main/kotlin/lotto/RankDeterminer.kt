package lotto

object RankDeterminer {
    fun determine(lotto: Lotto, winningNumbers: List<Int>, bonusNumber: Int): Rank? {
        val matchCount = lotto.countMatch(winningNumbers)
        val bonusMatch = lotto.hasBonus(bonusNumber)

        return when {
            matchCount == 6 -> Rank.FIRST
            matchCount == 5 && bonusMatch -> Rank.SECOND
            matchCount == 5 -> Rank.THIRD
            matchCount == 4 -> Rank.FOURTH
            matchCount == 3 -> Rank.FIFTH
            else -> null
        }
    }
}