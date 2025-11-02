package lotto.view

import lotto.domain.Lotto
import lotto.port.OutputPort

private const val STATISTICS_MESSAGE = "\n당첨 통계"

object OutputView : OutputPort {

    override fun printMessage(message: String) {
        println(message)
    }

    override fun printPurchaseQuantity(count: Int) {
        println("${count}개를 구매했습니다.")
    }

    override fun printLottoNumbers(lottos: List<Lotto>) {
        lottos.forEach { lotto ->
            println(lotto)
        }
    }

    override fun printRank(rankStatistics: List<Pair<String, Int>>) {
        rankStatistics.forEach { (description, count) ->
            println("$description - ${count}개")
        }
    }

    override fun printProfitRate(profitRate: Double) {
        println("총 수익률은 ${profitRate}%입니다.")
    }
}