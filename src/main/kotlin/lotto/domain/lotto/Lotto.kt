package lotto.domain.lotto

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
        val set = numbers.toSet()
        require(set.size == 6) { "[ERROR] 로또 번호는 중복될수 없습니다." }
    }

    fun numbers(): List<Int> {
        return numbers
    }

    // TODO: 추가 기능 구현
}