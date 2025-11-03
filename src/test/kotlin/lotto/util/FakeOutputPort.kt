package lotto.util

import lotto.model.Lotto
import lotto.port.OutputPort
import lotto.view.OutputMessage

class FakeOutputPort : OutputPort {

    private val output = mutableListOf<String>()

    fun getOutput(): String = output.joinToString("\n")

    override fun printMessage(message: String) {
        output.add(message)
    }

    override fun printPurchaseQuantity(count: Int) {
        output.add("${count}개를 구매했습니다.")
    }

    override fun printLottoNumbers(lottos: List<Lotto>) {
        lottos.forEach { lotto ->
            output.add(lotto.toString())
        }
    }

    override fun printRank(rankStatistics: List<Pair<String, Int>>) {
        rankStatistics.forEach { (description, count) ->
            output.add("$description - ${count}개")
        }
    }

    override fun printProfitRate(profitRate: Double) {
        output.add(OutputMessage.PROFIT_RATE.format(profitRate))
    }
}