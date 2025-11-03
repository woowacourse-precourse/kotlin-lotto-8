package lotto.model

import lotto.util.Constants

class Lotto(private val numbers: List<Int>) {
    init {
        val distinctNumbers = numbers.distinct()

        require(numbers.size == Constants.SIZE) { Constants.SIZE_MESSAGE }
        require(distinctNumbers.size == Constants.SIZE) { Constants.LOTTO_DUPLICATION_MESSAGE }
        require(numbers.all { it in Constants.MIN..Constants.MAX }) { Constants.LOTTO_DUPLICATION_MESSAGE }
    }

    override fun toString(): String {
        return numbers.joinToString(LOTTO_DELIMITER, LOTTO_PREFIX, LOTTO_POSTFIX)
    }

    fun getNumbers(): List<Int> = numbers.toList()

    companion object {
        fun from(numbers: List<Int>): Lotto {
            return Lotto(numbers.sorted())
        }

        private const val LOTTO_PREFIX = "["
        private const val LOTTO_POSTFIX = "]"
        private const val LOTTO_DELIMITER = ", "
    }
}