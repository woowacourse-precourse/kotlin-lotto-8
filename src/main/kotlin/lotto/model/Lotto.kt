package lotto.model

import lotto.util.Constants.ERROR_MESSAGE_PREFIX
import lotto.util.Constants.LOTTO_MAX_NUMBER
import lotto.util.Constants.LOTTO_MIN_NUMBER
import lotto.util.Constants.LOTTO_NUMBER_COUNT

class Lotto(private val numbers: List<Int>) {
	init {
		validateSize(numbers)
		validateDuplicates(numbers)
		validateRange(numbers)
	}
	
	private fun validateSize(numbers: List<Int>) {
		require(numbers.size == LOTTO_NUMBER_COUNT) { "$ERROR_MESSAGE_PREFIX 로또 번호는 ${LOTTO_NUMBER_COUNT}개여야 합니다." }
	}
	
	private fun validateDuplicates(numbers: List<Int>) {
		require(numbers.toSet().size == LOTTO_NUMBER_COUNT) { "$ERROR_MESSAGE_PREFIX 로또 번호에 중복된 숫자가 있습니다." }
	}
	
	private fun validateRange(numbers: List<Int>) {
		numbers.forEach {
			require(it in LOTTO_MIN_NUMBER..LOTTO_MAX_NUMBER) { "$ERROR_MESSAGE_PREFIX 로또 번호는 $LOTTO_MIN_NUMBER 부터 $LOTTO_MAX_NUMBER 사이의 숫자여야 합니다." }
		}
	}
	
	fun getSortedNumbers(): List<Int> = numbers.sorted()
	
	fun contains(number: Int): Boolean = numbers.contains(number)
}