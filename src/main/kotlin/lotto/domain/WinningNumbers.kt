package lotto.domain

import lotto.constant.LottoConstants.LOTTO_MAX_NUMBER
import lotto.constant.LottoConstants.LOTTO_MIN_NUMBER
import lotto.constant.LottoConstants.LOTTO_NUMBER_COUNT

class WinningNumbers(private val numbers: List<Int>, private val bonus: Int) {
    init {
        require(numbers.size == LOTTO_NUMBER_COUNT) { "[ERROR] 당첨 번호는 6개여야 합니다." }
        require(numbers.distinct().size == LOTTO_NUMBER_COUNT) { "[ERROR] 당첨 번호에 중복은 불가능합니다." }
        require(numbers.all { it in LOTTO_MIN_NUMBER..LOTTO_MAX_NUMBER }) { "[ERROR] 당첨 번호는 1~45 사이어야 합니다." }
        require(bonus in LOTTO_MIN_NUMBER..LOTTO_MAX_NUMBER) { "[ERROR] 보너스 번호는 1~45 사이어야 합니다." }
        require(bonus !in numbers) { "[ERROR] 보너스 번호는 기존 당첨 번호와 중복될 수 없습니다." }
    }

    fun getNumbers(): List<Int> = numbers
    fun getBouns(): Int = bonus
}