package lotto

import lotto.util.ErrorMessages

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { ErrorMessages.format(ErrorMessages.LOTTO_SIZE) }
        require(numbers.distinct().size == numbers.size) { ErrorMessages.format(ErrorMessages.DUPLICATE_NUMBERS) }
        numbers.forEach { require(it in 1..45) { ErrorMessages.format(ErrorMessages.OUT_OF_RANGE) } }
    }

    fun matchCount(winningNumbers: List<Int>): Int {
        return numbers.count { it in winningNumbers }
    }

    fun contains(number: Int): Boolean {
        return number in numbers
    }

    fun printLotto() {
        println(numbers)
    }
}
