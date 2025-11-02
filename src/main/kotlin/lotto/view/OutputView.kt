package lotto.view

import lotto.Lotto
import lotto.model.LottoResult
import lotto.model.Rank

class OutputView {

    fun printTicketCount(count: Int) {
        println("\n${count}개를 구매했습니다.")
    }

    fun printLottos(lottos: List<Lotto>) {
        lottos.forEach { lotto ->
            println(lotto)
        }
    }

    fun printWinningStatistics(result: LottoResult, purchaseAmount: Int) {
        println("\n당첨 통계")
        println("---")
        printRankResult(Rank.FIFTH, result)
        printRankResult(Rank.FOURTH, result)
        printRankResult(Rank.THIRD, result)
        printRankResult(Rank.SECOND, result)
        printRankResult(Rank.FIRST, result)
        printProfitRate(result.calculateProfitRate(purchaseAmount))
    }

    private fun printRankResult(rank: Rank, result: LottoResult) {
        val count = result.getWinningCount(rank)
        val message = createRankMessage(rank)
        println("$message (${formatPrize(rank.prize)}원) - ${count}개")
    }

    private fun formatPrize(prize: Int): String {
        return "%,d".format(prize)
    }

    private fun createRankMessage(rank: Rank): String {
        return when (rank) {
            Rank.SECOND -> "${rank.matchCount}개 일치, 보너스 볼 일치"
            else -> "${rank.matchCount}개 일치"
        }
    }

    private fun printProfitRate(rate: Double) {
        println("총 수익률은 %.1f%%입니다.".format(rate))
    }

    fun printError(message: String) {
        println(message)
    }
}