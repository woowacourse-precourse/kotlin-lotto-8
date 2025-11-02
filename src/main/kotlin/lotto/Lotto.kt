package lotto

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == LOTTO_SIZE) { ERROR_SIZE }
        require(numbers.size == numbers.toSet().size) { ERROR_DUPLICATE }
        require(numbers.all { it in MIN_NUMBER..MAX_NUMBER }) { ERROR_RANGE }
    }

    // TODO: 추가 기능 구현
    fun contains(number: Int): Boolean {
        return number in numbers
    }

    fun getMatchCount(otherLotto: Lotto): Int {
        return this.numbers.intersect(otherLotto.numbers).size
    }

    fun getNumbers(): List<Int> {
        return numbers
    }

    companion object {
        const val LOTTO_PRICE = 1000
        const val LOTTO_SIZE = 6
        const val MIN_NUMBER = 1
        const val MAX_NUMBER = 45

        const val ERROR_SIZE = "[ERROR] 로또 번호는 6개여야 합니다."
        const val ERROR_DUPLICATE = "[ERROR] 로또 번호에 중복된 숫자가 있으면 안 됩니다."
        const val ERROR_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."
    }
}
