package lotto

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
        validateDuplicate()
        validateRange()
    }

    private fun validateDuplicate() {
        require(numbers.size == numbers.toSet().size) { "[ERROR] 로또 번호는 중복될 수 없습니다." }
    }

    private fun validateRange() {
        require(numbers.all { it in LOTTO_NUMBER_RANGE }) { "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다." }
    }

    fun countMatchingNumbers(winningNumbers: List<Int>): Int {
        return numbers.count { it in winningNumbers }
    }

    fun contains(number: Int): Boolean {
        return number in numbers
    }

    fun getNumbers(): List<Int> {
        return numbers.sorted()
    }

    companion object {
        private val LOTTO_NUMBER_RANGE = 1..45
    }
}
