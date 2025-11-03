package lotto.domain

import lotto.constant.LottoConstants

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == LottoConstants.LOTTO_NUMBER_COUNT) {
            "[ERROR] 로또 번호는 ${LottoConstants.LOTTO_NUMBER_COUNT}개여야 합니다."
        }
        validateNumberRange()
        validateDuplication()
    }

    private fun validateNumberRange() {
        require(numbers.all { it in LottoConstants.MIN_LOTTO_NUMBER..LottoConstants.MAX_LOTTO_NUMBER }) {
            "[ERROR] 로또 번호는 ${LottoConstants.MIN_LOTTO_NUMBER}부터 ${LottoConstants.MAX_LOTTO_NUMBER} 사이의 숫자여야 합니다."
        }
    }

    private fun validateDuplication() {
        require(numbers.size == numbers.toSet().size) {
            "[ERROR] 로또 번호는 중복될 수 없습니다."
        }
    }

    fun getNumbers(): List<Int> {
        return numbers.sorted()
    }

    fun countMatchingNumbers(winningNumbers: List<Int>): Int {
        return numbers.count { it in winningNumbers }
    }

    fun containsBonus(bonusNumber: Int): Boolean {
        return bonusNumber in numbers
    }
}