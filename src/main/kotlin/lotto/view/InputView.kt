package lotto.view

import camp.nextstep.edu.missionutils.Console
import lotto.util.Constants.ERROR_MESSAGE_PREFIX
import lotto.util.Constants.INPUT_BONUS_NUMBER
import lotto.util.Constants.INPUT_PURCHASE_AMOUNT
import lotto.util.Constants.INPUT_WINNING_NUMBERS
import lotto.util.Constants.LOTTO_MAX_NUMBER
import lotto.util.Constants.LOTTO_MIN_NUMBER
import lotto.util.Constants.LOTTO_NUMBER_COUNT
import lotto.util.Constants.LOTTO_PRICE

object InputView {
	
	fun readPurchaseAmount(): Int {
		println(INPUT_PURCHASE_AMOUNT)
		val input = Console.readLine()
		validatePurchaseAmount(input)
		println()
		return input.toInt()
	}
	
	private fun validatePurchaseAmount(input: String) {
		val amount = input.toIntOrNull()
		require(amount != null) { "$ERROR_MESSAGE_PREFIX 숫자를 입력해야 합니다." }
		require(amount > 0) { "$ERROR_MESSAGE_PREFIX 0보다 큰 금액을 입력해야 합니다." }
		require(amount % LOTTO_PRICE == 0) { "$ERROR_MESSAGE_PREFIX $LOTTO_PRICE 원 단위로 입력해야 합니다." }
	}
	
	fun readWinningNumbers(): List<Int> {
		println(INPUT_WINNING_NUMBERS)
		val input = Console.readLine()
		val numbers = parseWinningNumbers(input)
		validateWinningNumbers(numbers)
		println()
		return numbers
	}
	
	private fun parseWinningNumbers(input: String): List<Int> {
		val numberStrings = input.split(",")
		require(numberStrings.size == LOTTO_NUMBER_COUNT) { "$ERROR_MESSAGE_PREFIX 당첨 번호는 ${LOTTO_NUMBER_COUNT}개여야 합니다." }
		return numberStrings.map {
			it.toIntOrNull() ?: throw IllegalArgumentException("$ERROR_MESSAGE_PREFIX 숫자를 입력해야 합니다.")
		}
	}
	
	private fun validateWinningNumbers(numbers: List<Int>) {
		require(numbers.toSet().size == LOTTO_NUMBER_COUNT) { "$ERROR_MESSAGE_PREFIX 당첨 번호에 중복된 숫자가 있습니다." }
		numbers.forEach {
			require(it in LOTTO_MIN_NUMBER..LOTTO_MAX_NUMBER) { "$ERROR_MESSAGE_PREFIX 당첨 번호는 $LOTTO_MIN_NUMBER~$LOTTO_MAX_NUMBER 사이의 숫자여야 합니다." }
		}
	}
	
	fun readBonusNumber(winningNumbers: List<Int>): Int {
		println(INPUT_BONUS_NUMBER)
		val input = Console.readLine()
		val bonusNumber = input.toIntOrNull()
		validateBonusNumber(bonusNumber, winningNumbers)
		println()
		return bonusNumber!!
	}
	
	private fun validateBonusNumber(number: Int?, winningNumbers: List<Int>) {
		require(number != null) { "$ERROR_MESSAGE_PREFIX 숫자를 입력해야 합니다." }
		require(number in LOTTO_MIN_NUMBER..LOTTO_MAX_NUMBER) { "$ERROR_MESSAGE_PREFIX 보너스 번호는 $LOTTO_MIN_NUMBER~$LOTTO_MAX_NUMBER 사이의 숫자여야 합니다." }
		require(number !in winningNumbers) { "$ERROR_MESSAGE_PREFIX 보너스 번호는 당첨 번호와 중복될 수 없습니다." }
	}
}