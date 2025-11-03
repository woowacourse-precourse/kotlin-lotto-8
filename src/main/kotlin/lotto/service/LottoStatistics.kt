package lotto.service

import lotto.domain.Lotto
import lotto.domain.Rank

class LottoStatistics(
    private val lottos: List<Lotto>,
    private val winningNumbers: List<Int>,
    private val bonusNumber: Int
) {
    private val rankCounts: Map<Rank, Int> by lazy {
        calculateRankCounts()
    }

    private fun calculateRankCounts(): Map<Rank, Int> {
        val counts = mutableMapOf<Rank, Int>()

        lottos.forEach { lotto ->
            val rank = determineRank(lotto)
            counts[rank] = counts.getOrDefault(rank, 0) + 1
        }

        return counts
    }

    private fun determineRank(lotto: Lotto): Rank {
        val matchCount = lotto.countMatchingNumbers(winningNumbers)
        val bonusMatch = lotto.containsBonus(bonusNumber)

        return when {
            matchCount == 6 -> Rank.FIRST
            matchCount == 5 && bonusMatch -> Rank.SECOND
            matchCount == 5 -> Rank.THIRD
            matchCount == 4 -> Rank.FOURTH
            matchCount == 3 -> Rank.FIFTH
            else -> Rank.NONE
        }
    }

    fun getRankCount(rank: Rank): Int {
        return rankCounts.getOrDefault(rank, 0)
    }

    fun calculateTotalPrize(): Long {
        return rankCounts.entries.sumOf { (rank, count) ->
            rank.prize * count
        }
    }

    fun calculateProfitRate(purchaseAmount: Int): Double {
        val totalPrize = calculateTotalPrize()
        return (totalPrize.toDouble() / purchaseAmount) * 100
    }
}