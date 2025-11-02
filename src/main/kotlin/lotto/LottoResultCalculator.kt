package lotto

import kotlin.math.roundToLong

object LottoResultCalculator {
    private const val INITIAL_PRIZE = 0L
    private const val DEFAULT_COUNT = 0 // (calculateStatistics에서 사용)
    private const val PERCENTAGE_MULTIPLIER = 100.0
    private const val ROUNDING_DECIMAL_PLACE = 10.0

    fun calculateRank(myLotto: Lotto, winningLotto: Lotto, bonusNumber: Int): Rank {
        val matchCount = myLotto.getMatchCount(winningLotto)
        val hasBonus = myLotto.contains(bonusNumber)

        return Rank.of(matchCount, hasBonus)
    }

    fun calculateStatistics(myLottos: List<Lotto>, winningLotto: Lotto, bonusNumber: Int): Map<Rank, Int> {
        val ranks = myLottos.map { calculateRank(it, winningLotto, bonusNumber) }
        val stats = ranks.groupingBy { it }.eachCount()
        val allRanksMap = Rank.values().associateWith { DEFAULT_COUNT }

        return allRanksMap + stats
    }

    fun calculateProfitRate(stats: Map<Rank, Int>, inputMoney: Int): Double {
        var totalPrize = INITIAL_PRIZE
        stats.forEach { (rank, count) ->
            totalPrize += rank.prizeMoney * count
        }

        val profitRate = (totalPrize.toDouble() / inputMoney.toDouble()) * PERCENTAGE_MULTIPLIER

        return (profitRate * ROUNDING_DECIMAL_PLACE).roundToLong() / ROUNDING_DECIMAL_PLACE
    }
}