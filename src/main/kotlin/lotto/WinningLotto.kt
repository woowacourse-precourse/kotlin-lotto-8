package lotto

class WinningLotto(
    private val winningNumbers: Lotto,
    private val bonusNumber: Int
) {
    init {
        validateBonusNumber()
    }

    private fun validateBonusNumber() {
        require(bonusNumber in LOTTO_NUMBER_RANGE) { "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다." }
        require(!winningNumbers.contains(bonusNumber)) { "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다." }
    }

    fun match(lotto: Lotto): Rank? {
        val matchCount = lotto.countMatchingNumbers(winningNumbers.getNumbers())
        val bonusMatch = lotto.contains(bonusNumber)
        return Rank.of(matchCount, bonusMatch)
    }

    companion object {
        private val LOTTO_NUMBER_RANGE = 1..45
    }
}
