package lotto.view

import lotto.domain.model.Lotto
import lotto.domain.model.LottoRank
import lotto.domain.model.LottoResult
import lotto.util.ERROR_PREFIX

object OutputView {
    private const val PURCHASE_COUNT_MESSAGE = "%d개를 구매했습니다."
    private const val WINNING_STATISTICS_HEADER = "당첨 통계\n---"

    fun printErrorMessage(message: String) = println("$ERROR_PREFIX$message")

    fun printLottos(lottos: List<Lotto>) {
        println(PURCHASE_COUNT_MESSAGE.format(lottos.size))
        lottos.forEach { lotto ->
            println(lotto)
        }
        println()
    }

    fun printWinningResult(lottoResult: LottoResult) {
        println(WINNING_STATISTICS_HEADER)
        LottoRank.entries.filter { it != LottoRank.MISS }.sortedBy { it.winningMoney }.forEach { rank ->
            val count = lottoResult.rankCounts.getOrDefault(rank, 0)
            val message = when (rank) {
                LottoRank.SECOND -> "${rank.matchCount}개 일치, 보너스 볼 일치 (%,d원) - ${count}개".format(rank.winningMoney)
                else -> "${rank.matchCount}개 일치 (%,d원) - ${count}개".format(rank.winningMoney)
            }
            println(message)
        }
    }

    fun printProfitRate(profitRate: Double) {
        println("총 수익률은 %.1f%%입니다.".format(profitRate))
    }
}
