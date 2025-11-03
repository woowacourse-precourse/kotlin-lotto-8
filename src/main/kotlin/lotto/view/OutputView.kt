package lotto.view

import lotto.model.Lotto
import lotto.model.LottoRank
import lotto.util.Constants.PURCHASE_COUNT_MESSAGE
import lotto.util.Constants.TOTAL_PROFIT_RATE_MESSAGE
import lotto.util.Constants.WINNING_STATISTICS_HEADER
import java.text.NumberFormat
import kotlin.collections.forEach

object OutputView {
	fun printPurchasedLottos(lottos: List<Lotto>) {
		println(PURCHASE_COUNT_MESSAGE.format(lottos.size))
		lottos.forEach {
			println(it.getSortedNumbers())
		}
		println() // 개행
	}
	
	fun printWinningStatistics(statistics: Map<LottoRank, Int>, profitRate: Double) {
		println(WINNING_STATISTICS_HEADER)
		val numberFormat = NumberFormat.getInstance()
		
		LottoRank.values().filterNot { it == LottoRank.NONE }.reversed().forEach { rank ->
			val prizeMoney = numberFormat.format(rank.prizeMoney)
			val count = statistics.getOrDefault(rank, 0)
			println("${rank.matchMessage} (${prizeMoney}원) - ${count}개")
		}
		println(TOTAL_PROFIT_RATE_MESSAGE.format(profitRate))
	}

	fun printError(message: String?) {
		println(message ?: "[ERROR] 알 수 없는 오류가 발생했습니다.")
	}
}