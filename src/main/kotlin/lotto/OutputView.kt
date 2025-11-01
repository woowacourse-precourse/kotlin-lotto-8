package lotto

import kotlin.math.round

object OutputView {
    fun printPurchasedLottos(lottos: List<Lotto>) {
        println("\n${lottos.size}개를 구매했습니다.")
        lottos.forEach { lotto ->
            println(lotto.getNumbers())
        }
    }

    fun printStatistics(result: LottoResult, purchaseAmount: Int) {
        println("\n당첨 통계")
        println("---")
        printRankResults(result.getRankCounts())
        printProfitRate(result.calculateProfitRate(purchaseAmount))
    }

    private fun printRankResults(rankCounts: Map<Rank, Int>) {
        val ranksInOrder = listOf(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST)
        ranksInOrder.forEach { rank ->
            val count = rankCounts[rank] ?: 0
            println(formatRankResult(rank, count))
        }
    }

    private fun formatRankResult(rank: Rank, count: Int): String {
        val matchInfo = when (rank) {
            Rank.SECOND -> "${rank.matchCount}개 일치, 보너스 볼 일치"
            else -> "${rank.matchCount}개 일치"
        }
        return "$matchInfo (${formatPrize(rank.prize)}원) - ${count}개"
    }

    private fun formatPrize(prize: Long): String {
        return "%,d".format(prize)
    }

    private fun printProfitRate(profitRate: Double) {
        val roundedRate = round(profitRate * 10) / 10
        println("총 수익률은 ${roundedRate}%입니다.")
    }
}
