package lotto.view

import lotto.model.Lotto
import lotto.port.OutputPort
import lotto.util.Constants

object OutputView : OutputPort {
    override fun printMessage(message: String) {
        println(message)
    }

    override fun printPurchaseQuantity(count: Int) {
        println(Constants.PURCHASE_QUANTITY.format(count))
    }

    override fun printLottoNumbers(lottos: List<Lotto>) {
        lottos.forEach { lotto ->
            println(lotto)
        }
    }

    override fun printRank(rankStatistics: List<Pair<String, Int>>) {
        rankStatistics.forEach { (description, count) ->
            println(Constants.RANK.format(description, count))
        }
    }

    override fun printProfitRate(profitRate: Double) {
        println(Constants.PROFIT_RATE.format(profitRate))
    }
}