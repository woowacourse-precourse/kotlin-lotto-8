package lotto.domain

class Lotto(private val numbers: List<Int>) {
    init {
        val distinctNumbers = numbers.distinct()

        require(numbers.size == LOTTO_SIZE) { "[ERROR] 로또 번호는 6개여야 합니다." }
        require(distinctNumbers.size == LOTTO_SIZE) { "[ERROR] 로또 번호는 중복될 수 없습니다." }
        require(numbers.all { it in 1..45 }) {"[ERROR] 로또 번호는 1~45사이의 숫자여야 합니다."}
    }

    override fun toString(): String {
        return numbers.joinToString(", ", "[", "]")
    }

    fun getNumbers(): List<Int> = numbers.toList()

    companion object {
        fun from(numbers: List<Int>): Lotto {
            return Lotto(numbers.sorted())
        }

        private const val LOTTO_SIZE = 6
    }
}