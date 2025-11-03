package lotto.model

import lotto.util.Constants.LOTTO_PRICE
import lotto.util.ErrorMessages.ERROR_PURCHASE_MINIMUM
import kotlin.math.roundToLong

object LottoStatistics {
    fun calculatePrize(lottos: List<Lotto>, lottoMatcher: LottoMatcher): Map<LottoResult, Int> {
        val statistics = LottoResult.entries.associateWith { 0 }.toMutableMap()

        lottos.forEach { lotto ->
            val place = lottoMatcher.determinePlace(lotto)
            statistics[place] = statistics.getOrDefault(place, 0) + 1
        }

        return statistics.toMap()
    }

    fun calculateTotalPrize(statistics: Map<LottoResult, Int>): Long = statistics.entries.sumOf { (place, count) ->
        place.prize * count
    }

    fun calculateReturnRate(totalPrize: Long, purchaseAmount: Int): Double {
        if (purchaseAmount == 0) return 0.0

        check(purchaseAmount > LOTTO_PRICE) { ERROR_PURCHASE_MINIMUM }

        val rate = (totalPrize.toDouble() / purchaseAmount.toDouble()) * 100.0
        return (rate * 10.0).roundToLong() / 10.0
    }
}
