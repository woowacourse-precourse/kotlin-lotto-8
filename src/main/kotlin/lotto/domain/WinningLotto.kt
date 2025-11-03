package lotto.domain

class WinningLotto(val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "당첨 번호는 6개여야 합니다." }
        require(numbers.toSet().size == 6) { "당첨 번호는 중복될 수 없습니다." }
        require(numbers.all { it in 1..45 }) { "당첨 번호는 1부터 45 사이의 숫자여야 합니다." }
    }
}
