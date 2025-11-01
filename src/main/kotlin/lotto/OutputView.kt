package lotto

object OutputView {
    fun printLottos(lottos: List<Lotto>) {
        println("\n${lottos.size}개를 구매했습니다.")
        lottos.forEach { lotto ->
            println(lotto.getNumbers())
        }
    }

    fun printResults(result: LottoResult, purchaseAmount: Int) {
        println("\n당첨 통계")
        println("---")
        printRankStatistics(result)
        printProfitRate(result, purchaseAmount)
    }

    private fun printRankStatistics(result: LottoResult) {
        Rank.entries.reversed().forEach { rank ->
            val count = result.getCountByRank(rank)
            println(formatRankMessage(rank, count))
        }
    }

    private fun formatRankMessage(rank: Rank, count: Int): String {
        return when (rank) {
            Rank.SECOND -> "${rank.matchCount}개 일치, 보너스 볼 일치 (${formatPrize(rank.prize)}) - ${count}개"
            else -> "${rank.matchCount}개 일치 (${formatPrize(rank.prize)}) - ${count}개"
        }
    }

    private fun formatPrize(prize: Long): String {
        return "%,d원".format(prize)
    }

    private fun printProfitRate(result: LottoResult, purchaseAmount: Int) {
        val profitRate = result.calculateProfitRate(purchaseAmount)
        println("총 수익률은 %.1f%%입니다.".format(profitRate))
    }

    fun printError(message: String) {
        println(message)
    }
}
