package lotto.domain.result


import lotto.exception.ErrorMessage

class LottoDraw : Iterable<Numeric> {
    private val numbers = mutableListOf<Numeric>()

    fun addBonusNumber(number: BonusNumber) {
        numbers.add(number)
    }

    fun addWinningNumber(number: WinnerNumber) {
        numbers.add(number)
    }

    override fun iterator(): Iterator<Numeric> {
        return numbers.iterator()
    }
}