package lotto.port

import lotto.domain.Lotto
import lotto.domain.LottoRank

interface OutputPort {
    fun printMessage(message: String)
    fun printPurchaseQuantity(count: Int)
    fun printLottoNumbers(lottos: List<Lotto>)
    fun printRank(rankStatistics: List<Pair<String, Int>>)
    fun printProfitRate(profitRate: Double)
}