package lotto.view

import lotto.dto.StatisticsRow

interface View {
    fun readPurchaseAmount(): String
    fun readWinningNumbers(): String
    fun readBonusNumber(): String

    fun printLottoCount(count: Int)
    fun printLottos(lottos: List<List<Int>>)
    fun printStatistics(rows: List<StatisticsRow>)
    fun printReturnRate(rate: Double)
    fun printError(error: String)
}
