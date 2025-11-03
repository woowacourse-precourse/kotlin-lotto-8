package lotto

private const val LOTTO_NUMBER_COUNT = 6
private const val MIN_LOTTO_NUMBER = 1
private const val MAX_LOTTO_NUMBER = 45

class Lotto(private val numbers: List<Int>) {
    init {
        validateSize(numbers)
        validateDuplicates(numbers)
        validateRange(numbers)
    }

    fun getSortedNumbers(): List<Int> {
        return numbers.sorted()
    }

    fun contains(number: Int): Boolean {
        return numbers.contains(number)
    }

    fun countMatches(winningNumbers: List<Int>): Int {
        return numbers.filter { winningNumbers.contains(it) }.count()
    }

    private fun validateSize(numbers: List<Int>) {
        require(numbers.size == LOTTO_NUMBER_COUNT) {
            "[ERROR] 로또 번호는 ${LOTTO_NUMBER_COUNT}개여야 합니다."
        }
    }

    private fun validateDuplicates(numbers: List<Int>) {
        val uniqueNumbers = numbers.toSet()
        require(uniqueNumbers.size == numbers.size) {
            "[ERROR] 로또 번호에 중복된 숫자가 있으면 안 됩니다."
        }
    }

    private fun validateRange(numbers: List<Int>) {
        for (number in numbers) {
            require(number in MIN_LOTTO_NUMBER..MAX_LOTTO_NUMBER) {
                "[ERROR] 로또 번호는 ${MIN_LOTTO_NUMBER}부터 ${MAX_LOTTO_NUMBER} 사이의 숫자여야 합니다."
            }
        }
    }
}
