package lotto.model

data class LottoResult(
    val lottos: List<Lotto>,
    val rankCount: Map<LottoRank, Int>,
    val purchaseAmount: Long
) {
    val totalPrize: Long = rankCount.entries.sumOf { (rank, count) ->
        rank.prizeAmount * count
    }

    val profitRate: Double = (totalPrize.toDouble() / purchaseAmount) * 100

    fun toRankStatistics(): List<Pair<String, Int>> {
        return LottoRank.entries
            .filter { it != LottoRank.NONE }
            .map { rank ->
                rank.description to rankCount.getOrDefault(rank, 0)
            }
    }
}