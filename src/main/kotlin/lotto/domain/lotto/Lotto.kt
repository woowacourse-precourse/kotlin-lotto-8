package lotto.domain.lotto

import lotto.domain.dto.LottoMatchResultDto
import lotto.domain.numbers.BonusNumber
import lotto.domain.lotto.LottoDraw
import lotto.domain.numbers.WinnerNumber
import lotto.exception.ErrorMessage

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { ErrorMessage.TICKET_NUMBERS_MUST_BE_6.message }
        val set = numbers.toSet()
        require(set.size == 6) { ErrorMessage.TICKET_NUMBERS_MUST_BE_UNIQUE.message }
    }

    fun evaluateMatches(numeric: LottoDraw): LottoMatchResultDto {

        val lottoMatchResult = LottoMatchResultDto()
        val numberSet = numbers.toSet()
        for (numbersTestNumeric in numeric) {
            if (numbersTestNumeric is BonusNumber && numberSet.contains(numbersTestNumeric.asInt())) {
                lottoMatchResult.isBonusMatched = true
            }
            if (numbersTestNumeric is WinnerNumber && numberSet.contains(numbersTestNumeric.asInt())) {
                lottoMatchResult.matchCount++
            }
        }
        return lottoMatchResult
    }

    // TODO: 추가 기능 구현
}