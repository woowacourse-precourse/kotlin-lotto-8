package lotto.domain

data class LottoResult(
    val lottos: List<Lotto>,
    val rankCount: Map<LottoRank, Int>,
    val purchaseAmount: Long
) {
    val totalPrize: Long = rankCount.entries.sumOf { (rank, count) ->
        rank.prizeAmount * count
    }

    val profitRate: Double = (totalPrize.toDouble() / purchaseAmount) * 100
}