package lotto.domain

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
        require(numbers.distinct().size == 6) { "[ERROR] 로또 번호는 6개의 중복되지 않는 숫자여야 합니다." }
        numbers.forEach { require(it in 1..45) { "[ERROR] 로또 번호는 1~45 사이의 숫자여야 합니다." } }
    }

    // TODO: 추가 기능 구현
    fun getNumbers(): List<Int> {
        return numbers.toList()
    }

    override fun toString(): String {
        return "[${numbers.joinToString(", ")}]"
    }
}