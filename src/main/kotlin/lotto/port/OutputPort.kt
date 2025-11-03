package lotto.port

import lotto.model.Lotto

interface OutputPort {
    fun printMessage(message: String)
    fun printPurchaseQuantity(count: Int)
    fun printLottoNumbers(lottos: List<Lotto>)
    fun printRank(rankStatistics: List<Pair<String, Int>>)
    fun printProfitRate(profitRate: Double)
}