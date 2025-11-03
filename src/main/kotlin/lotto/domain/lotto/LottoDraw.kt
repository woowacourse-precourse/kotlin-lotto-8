package lotto.domain.lotto

import lotto.domain.numbers.BonusNumber
import lotto.domain.numbers.Numeric
import lotto.domain.numbers.WinnerNumber
import lotto.exception.ErrorMessage

class LottoDraw : Iterable<Numeric> {
    private val numbers = mutableListOf<Numeric>()

    fun winningCount(): Int =
        numbers.count { it is WinnerNumber }

    fun hasBonus(): Boolean =
        numbers.any { it is BonusNumber }

    fun isComplete(): Boolean =
        winningCount() == 6 && hasBonus()


    fun addBonusNumber(number: BonusNumber) {
        require(numbers.none { it.asInt() == number.asInt() }) { ErrorMessage.BONUS_NUMBER_MUST_BE_DISTINCT_FROM_WINNING.message }
        numbers.add(number)
    }

    fun addWinningNumber(number: WinnerNumber) {
        numbers.add(number)
    }


    override fun iterator(): Iterator<Numeric> {
        return numbers.iterator()
    }
}