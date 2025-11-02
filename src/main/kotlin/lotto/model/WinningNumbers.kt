package lotto.model

import lotto.Lotto

class WinningNumbers(private val numbers: List<Int>, private val bonusNumber: Int) {

    init {
        validateWinningNumbers()
        validateBonusNumber()
    }

    private fun validateWinningNumbers() {
        require(numbers.size == 6) { ERROR_WINNING_NUMBER_COUNT }
        require(numbers.all { it in LOTTO_NUMBER_RANGE }) { ERROR_WINNING_NUMBER_RANGE }
        require(numbers.distinct().size == 6) { ERROR_WINNING_NUMBER_DUPLICATED }
    }

    private fun validateBonusNumber() {
        require(bonusNumber in LOTTO_NUMBER_RANGE) { ERROR_BONUS_NUMBER_RANGE }
        require(bonusNumber !in numbers) { ERROR_BONUS_NUMBER_DUPLICATED }
    }

    /**
     * 로또와 당첨 번호를 비교하여 등수를 판별
     */
    fun match(lotto: Lotto): Rank {
        val matchCount = lotto.countMatches(numbers)
        val bonusMatch = lotto.containsNumber(bonusNumber)
        return Rank.getRankFromMatch(matchCount, bonusMatch)
    }

    companion object {
        private val LOTTO_NUMBER_RANGE = 1..45
        private const val ERROR_WINNING_NUMBER_COUNT = "[ERROR] 당첨 번호는 6개여야 합니다."
        private const val ERROR_WINNING_NUMBER_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."
        private const val ERROR_WINNING_NUMBER_DUPLICATED = "[ERROR] 당첨 번호는 중복될 수 없습니다."
        private const val ERROR_BONUS_NUMBER_RANGE = "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다."
        private const val ERROR_BONUS_NUMBER_DUPLICATED = "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."
    }
}
