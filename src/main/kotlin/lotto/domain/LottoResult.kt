package lotto.domain

class LottoResult(val rankCounts: Map<LottoRank, Int>) {
    fun getTotalWinningMoney(): Long {
        return rankCounts.entries.sumOf { (rank, count) ->
            rank.winningMoney * count
        }
    }
}
