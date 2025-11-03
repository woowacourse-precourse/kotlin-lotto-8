package lotto.view

import lotto.domain.Lotto
import lotto.domain.Rank
import lotto.service.LottoStatistics

object OutputView {
    fun printPurchaseResult(lottos: List<Lotto>) {
        println()
        println("${lottos.size}개를 구매했습니다.")
        lottos.forEach { lotto ->
            println(lotto.getNumbers())
        }
    }

    fun printStatistics(statistics: LottoStatistics, purchaseAmount: Int) {
        println()
        println("당첨 통계")
        println("---")

        printRankStatistics(statistics)
        printProfitRate(statistics, purchaseAmount)
    }

    private fun printRankStatistics(statistics: LottoStatistics) {
        listOf(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST).forEach { rank ->
            val count = statistics.getRankCount(rank)
            println("${rank.getDescription()} - ${count}개")
        }
    }

    private fun printProfitRate(statistics: LottoStatistics, purchaseAmount: Int) {
        val profitRate = statistics.calculateProfitRate(purchaseAmount)
        val formattedRate = formatProfitRate(profitRate)
        println("총 수익률은 ${formattedRate}%입니다.")
    }

    private fun formatProfitRate(rate: Double): String {
        return "%.1f".format(rate)
    }
}