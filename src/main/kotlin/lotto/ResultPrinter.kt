package lotto

import java.text.DecimalFormat

object ResultPrinter {
    private val moneyFormat = DecimalFormat("#,###")

    fun printStatistics(resultMap: Map<Rank, Int>, spent: Int) {
        println()
        println("당첨 통계")
        println("---")

        printLine("3개 일치", Rank.FIFTH, resultMap)
        printLine("4개 일치", Rank.FOURTH, resultMap)
        printLine("5개 일치", Rank.THIRD, resultMap)
        printLine("5개 일치, 보너스 볼 일치", Rank.SECOND, resultMap)
        printLine("6개 일치", Rank.FIRST, resultMap)

        val totalPrize = resultMap.entries.sumOf { (rank, count) -> rank.prize * count }
        val yield = if (spent == 0) 0.0 else totalPrize.toDouble() / spent * 100.0
        println("총 수익률은 ${"%.1f".format(yield)}%입니다.")
    }

    private fun printLine(label: String, rank: Rank, map: Map<Rank, Int>) {
        val count = map.getOrDefault(rank, 0)
        val prize = moneyFormat.format(rank.prize)
        println("$label (${prize}원) - ${count}개")
    }
}