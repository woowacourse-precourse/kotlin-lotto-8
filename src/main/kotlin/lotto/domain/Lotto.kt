package lotto.domain

import lotto.constant.LottoConstants.LOTTO_MAX_NUMBER
import lotto.constant.LottoConstants.LOTTO_MIN_NUMBER
import lotto.constant.LottoConstants.LOTTO_NUMBER_COUNT

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == LOTTO_NUMBER_COUNT) { "[ERROR] 로또 번호는 6개여야 합니다." }
        require(numbers.distinct().size == LOTTO_NUMBER_COUNT) { "[ERROR] 로또 번호에 중복은 불가능합니다." }
        require(numbers.all { it in LOTTO_MIN_NUMBER..LOTTO_MAX_NUMBER }) {"[ERROR] 로또 번호는 1 ~ 45 사이어야합니다."}
    }

    fun getNumbers(): List<Int> = numbers.sorted()

    fun countMatch(winningNumbers: List<Int>): Int {
        return numbers.count { it in winningNumbers }
    }

    fun contain(number: Int): Boolean {
        return numbers.contains(number)
    }
}