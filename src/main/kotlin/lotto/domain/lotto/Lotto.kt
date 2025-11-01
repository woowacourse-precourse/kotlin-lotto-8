package lotto.domain.lotto

import lotto.domain.dto.LottoMatchResultDto
import lotto.domain.result.BonusNumber
import lotto.domain.result.Numeric
import lotto.domain.result.WinnerNumber

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
        val set = numbers.toSet()
        require(set.size == 6) { "[ERROR] 로또 번호는 중복될수 없습니다." }
    }

    fun evaluateMatches(numeric: List<Numeric>): LottoMatchResultDto {

        val lottoMatchResult = LottoMatchResultDto()
        val numberSet = numbers.toSet()
        for (numbersTestNumeric in numeric) {
            if (numbersTestNumeric is BonusNumber && numberSet.contains(numbersTestNumeric.asInt())) {
                lottoMatchResult.isBonusMatched = true
            }
            if (numbersTestNumeric is WinnerNumber && numberSet.contains(numbersTestNumeric.asInt())) {
                lottoMatchResult.matchWinnerNumberCount++
            }
        }
        return lottoMatchResult
    }

    // TODO: 추가 기능 구현
}