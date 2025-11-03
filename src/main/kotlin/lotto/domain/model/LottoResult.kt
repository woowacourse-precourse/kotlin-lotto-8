package lotto.domain.model

class LottoResult(val rankCounts: Map<LottoRank, Int>) {
    fun getTotalWinningMoney(): Long {
        return rankCounts.entries.sumOf { (rank, count) ->
            rank.winningMoney * count
        }
    }

    fun calculateProfitRate(purchaseAmount: Int): Double {
        val totalWinningMoney = getTotalWinningMoney()
        return (totalWinningMoney.toDouble() / purchaseAmount) * 100
    }
}
