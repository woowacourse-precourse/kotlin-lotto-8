package lotto.model

class WinningLotto(private val winningNumbers: Lotto, private val bonusNumber: Int) {
	
	fun calculateRank(lotto: Lotto): LottoRank {
		val matchCount = calculateMatchCount(lotto)
		val matchBonus = lotto.contains(bonusNumber)
		return LottoRank.valueOf(matchCount, matchBonus)
	}
	
	private fun calculateMatchCount(lotto: Lotto): Int {
		return lotto.getSortedNumbers().count { winningNumbers.contains(it) }
	}

}