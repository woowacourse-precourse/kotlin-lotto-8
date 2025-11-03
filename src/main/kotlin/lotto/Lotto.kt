package lotto

class Lotto(private val numbers: List<Int>) {

    val numbersList: List<Int> = numbers.sorted()

    init {
        validate(numbersList)
    }

    private fun validate(nums: List<Int>) {
        require(nums.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
        require(nums.all { it in 1..45 }) { "[ERROR] 로또 번호는 1부터 45 사이여야 합니다." }
        require(nums.toSet().size == 6) { "[ERROR] 로또 번호는 중복될 수 없습니다." }
    }

    fun countMatch(winningNumbers: Collection<Int>): Int =
        numbersList.count { it in winningNumbers }

    fun hasBonus(bonusNumber: Int): Boolean = bonusNumber in numbersList

    override fun toString(): String = numbersList.toString()
}