package lotto

class LottoResult(
    private val lottos: List<Lotto>,
    private val winningNumbers: WinningNumbers
) {
    private val rankCounts: Map<Rank, Int> = countRanks()

    private fun countRanks(): Map<Rank, Int> {
        return lottos
            .map { winningNumbers.match(it) }
            .filter { it != Rank.NONE }
            .groupingBy { it }
            .eachCount()
    }

    fun getRankCounts(): Map<Rank, Int> {
        return Rank.entries
            .filter { it != Rank.NONE }
            .associateWith { rankCounts[it] ?: 0 }
    }

    fun calculateProfit(): Long {
        return rankCounts.entries.sumOf { (rank, count) ->
            rank.prize * count
        }
    }

    fun calculateProfitRate(purchaseAmount: Int): Double {
        val profit = calculateProfit()
        return (profit.toDouble() / purchaseAmount) * 100
    }
}
