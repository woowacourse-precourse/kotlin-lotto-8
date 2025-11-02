package lotto

class Lotto(private val numbers: List<Int>) {

    init {
        validateNumbers()
    }

    private fun validateNumbers() {
        require(numbers.size == 6) { ERROR_NUMBER_COUNT }
        require(numbers.all { it in LOTTO_NUMBER_RANGE }) { ERROR_NUMBER_RANGE }
        require(numbers.distinct().size == 6) { ERROR_NUMBER_DUPLICATED }
    }

    /**
     * 주어진 당첨 번호와 일치하는 개수를 반환
     */
    fun countMatches(winningNumbers: List<Int>): Int {
        return numbers.count { it in winningNumbers }
    }

    /**
     * 특정 번호(보너스 번호)를 포함하는지 확인
     */
    fun containsNumber(number: Int): Boolean {
        return number in numbers
    }

    /** 객체를 println 했을 때 번호 목록이 보이도록 toString을 재정의 */
    override fun toString(): String {
        return numbers.sorted().toString()
    }

    companion object {
        private val LOTTO_NUMBER_RANGE = 1..45
        private const val ERROR_NUMBER_COUNT = "[ERROR] 로또 번호는 6개여야 합니다."
        private const val ERROR_NUMBER_RANGE = "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."
        private const val ERROR_NUMBER_DUPLICATED = "[ERROR] 로또 번호는 중복될 수 없습니다."
    }
}