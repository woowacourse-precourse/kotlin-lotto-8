package lotto.service

import lotto.domain.Lotto
import lotto.domain.Rank
import lotto.domain.Result
import lotto.domain.WinningNumbers
import kotlin.collections.set

object ResultCalculator {

    fun calculateResult(lottos: List<Lotto>, winningNumbers: WinningNumbers): Result {
        val rankCounts = mutableMapOf<Rank, Int>().apply {
            Rank.entries.forEach { this[it] = 0 }
        }

        for (lotto in lottos) {
            val matchCount = lotto.countMatch(winningNumbers.getNumbers())
            val bonusMatch = lotto.contain(winningNumbers.getBouns())
            val rank = Rank.of(matchCount, bonusMatch)
            rankCounts[rank] = rankCounts.getValue(rank) + 1
        }

        return Result(rankCounts)
    }
}