package lotto

object OutputView {

    fun showTickets(tickets: List<Lotto>) {
        println("${tickets.size}개를 구매했습니다.")
        tickets.forEach { println(it.sortedNumbers()) }
    }

    fun showResult(results: List<LottoWinning>, purchaseAmount: Int) {
        println("당첨 통계")
        println("---")

        println("3개 일치 (5,000원) - ${results.count { it == LottoWinning.FIFTH }}개")
        println("4개 일치 (50,000원) - ${results.count { it == LottoWinning.FOURTH }}개")
        println("5개 일치 (1,500,000원) - ${results.count { it == LottoWinning.THIRD }}개")
        println("5개 일치, 보너스 볼 일치 (30,000,000원) - ${results.count { it == LottoWinning.SECOND }}개")
        println("6개 일치 (2,000,000,000원) - ${results.count { it == LottoWinning.FIRST }}개")

        val totalPrize = results.sumOf { it.prize }
        val rate = totalPrize.toDouble() / purchaseAmount * 100
        println("총 수익률은 %.1f%%입니다.".format(rate))
    }
}
