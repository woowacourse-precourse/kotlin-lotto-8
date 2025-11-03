package lotto.view

import lotto.model.Lotto
import lotto.port.OutputPort

object OutputView : OutputPort {

    override fun printMessage(message: String) {
        println(message)
    }

    override fun printPurchaseQuantity(count: Int) {
        println(OutputMessage.PURCHASE_QUANTITY.format(count))
    }

    override fun printLottoNumbers(lottos: List<Lotto>) {
        lottos.forEach { lotto ->
            println(lotto)
        }
    }

    override fun printRank(rankStatistics: List<Pair<String, Int>>) {
        rankStatistics.forEach { (description, count) ->
            println(OutputMessage.RANK.format(description, count))
        }
    }

    override fun printProfitRate(profitRate: Double) {
        println(OutputMessage.PROFIT_RATE.format(profitRate))
    }
}