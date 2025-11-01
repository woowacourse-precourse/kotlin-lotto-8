package lotto

class LottoResult(
    private val lottos: List<Lotto>,
    private val winningLotto: WinningLotto
) {
    private val results: Map<Rank, Int> = calculateResults()

    private fun calculateResults(): Map<Rank, Int> {
        return lottos
            .mapNotNull { winningLotto.match(it) }
            .groupBy { it }
            .mapValues { it.value.size }
    }

    fun getCountByRank(rank: Rank): Int {
        return results[rank] ?: 0
    }

    fun calculateProfitRate(purchaseAmount: Int): Double {
        val totalPrize = calculateTotalPrize()
        return (totalPrize.toDouble() / purchaseAmount) * 100
    }

    private fun calculateTotalPrize(): Long {
        return results.entries.sumOf { (rank, count) ->
            rank.prize * count
        }
    }
}
