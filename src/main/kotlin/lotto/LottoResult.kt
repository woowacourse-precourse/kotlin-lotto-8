package lotto

class LottoResult {
    fun calculate(lottos: List<Lotto>, winningNumbers: List<Int>, bonusNumber: Int): Map<Rank, Int> {
        val result = mutableMapOf<Rank, Int>()
        for (lotto in lottos) {
            val matchCount = lotto.countMatch(winningNumbers)
            val bonusMatch = lotto.hasBonus(bonusNumber)
            val rank = Rank.valueOf(matchCount, bonusMatch)
            result[rank] = result.getOrDefault(rank, 0) + 1
        }
        return result
    }
}
