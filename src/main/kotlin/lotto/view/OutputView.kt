package lotto.view

import lotto.domain.Lotto
import lotto.domain.Rank
import lotto.domain.Result
import kotlin.collections.forEach

object OutputView {

    fun showBuyCount(buyCount: Int) {
        println("${buyCount}개를 구매했습니다.")
    }

    fun showLottoNumber(lotto: List<Lotto>) {
        lotto.forEach { lotto ->
            println("[${lotto.getNumbers().joinToString(", ")}]")
        }
    }

    fun showResult(result: Result) {
        println("당첨 통계")
        println("---")
        val ranks = Rank.entries.filter { it != Rank.MISS }
        for (rank in ranks) {
            println(printRankResult(rank, result))
        }
        println("총 수익률은 ${"%.1f".format(result.yield())}%입니다.")
    }

    private fun printRankResult(rank: Rank, result: Result): String {
        val count = result.countOf(rank)
        return if (rank == Rank.SECOND) {
            "5개 일치, 보너스 볼 일치 (${"%,d".format(rank.price)}원) - ${count}개"
        } else {
            "${rank.matchCount}개 일치 (${"%,d".format(rank.price)}원) - ${count}개"
        }
    }
}