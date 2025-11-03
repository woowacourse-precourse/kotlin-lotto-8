package lotto

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { ErrorMessage.INVALID_LOTTO_SIZE }
        require(numbers.distinct().size == 6) { ErrorMessage.DUPLICATE_NUMBER }
        require(numbers.all { it in 1..45 }) { ErrorMessage.OUT_OF_RANGE }
    }

    // TODO: 추가 기능 구현
    fun matchCount(winningNumbers: List<Int>): Int =
        numbers.count { it in winningNumbers }

    fun hasBonus(bonus: Int): Boolean =
        bonus in numbers

    fun sortedNumbers(): List<Int> = numbers.sorted()
}
