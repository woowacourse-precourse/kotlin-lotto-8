package lotto.model

import lotto.util.Constants.LOTTO_NUMBER_COUNT
import lotto.util.Constants.MAX_LOTTO_NUMBER
import lotto.util.Constants.MIN_LOTTO_NUMBER
import lotto.util.ErrorMessages.ERROR_DUPLICATE_NUMBERS
import lotto.util.ErrorMessages.ERROR_INVALID_NUMBER_COUNT
import lotto.util.ErrorMessages.ERROR_INVALID_NUMBER_RANGE

@JvmInline
value class Lotto(private val numbers: IntArray) {
    init {
        require(numbers.size == LOTTO_NUMBER_COUNT) { ERROR_INVALID_NUMBER_COUNT }
        require(numbers.toSet().size == LOTTO_NUMBER_COUNT) { ERROR_DUPLICATE_NUMBERS }
        require(numbers.all { it in MIN_LOTTO_NUMBER..MAX_LOTTO_NUMBER }) { ERROR_INVALID_NUMBER_RANGE }
    }

    fun getSortedNumbers(): List<Int> = numbers.sorted()

    fun hasNumber(number: Int): Boolean = number in numbers

    fun countMatchingNumbers(winningNumbers: Set<Int>): Int = numbers.count { it in winningNumbers }
}
