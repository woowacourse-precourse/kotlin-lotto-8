package lotto.service

import lotto.utils.NumbersProvider
import lotto.domain.Price
import lotto.utils.RandomNumberProvider
import lotto.domain.dto.LottoResultDto
import lotto.domain.dto.LottoTicketDto
import lotto.domain.lotto.Lotto

import lotto.domain.lotto.LottoNumberGenerator
import lotto.domain.lotto.LottoText
import lotto.domain.numbers.BonusNumber
import lotto.domain.result.LottoMatchResult
import lotto.domain.lotto.LottoDraw
import lotto.domain.numbers.WinnerNumber
import lotto.domain.numbers.WinnerNumbers
import lotto.exception.ErrorMessage


class LottoService(private val price: Price, private val lottoNumberGenerator: LottoNumberGenerator) {

    private val lottoTickets = mutableListOf<Lotto>()

    private val lottoDraw = LottoDraw()

    fun purchaseLottoTickets(): List<LottoTicketDto> {
        check(lottoTickets.isEmpty()) { ErrorMessage.TICKETS_ALREADY_PURCHASED.message }
        val ticketCount = price.value / LottoText.THOUSAND_WON
        val generateTickets = lottoNumberGenerator.generateTickets(price)
        generateTickets.forEach { ticketNumber -> lottoTickets.add(Lotto(ticketNumber)) }
        return generateTickets.map { ticket -> LottoTicketDto(ticket) }
    }


    fun pickWinnerNumbers(input: String) {
        check(lottoTickets.isNotEmpty()) { ErrorMessage.TICKETS_MUST_BE_PURCHASED_FIRST.message }
        check(lottoDraw.winningCount() == 0) { ErrorMessage.WINNING_NUMBERS_ALREADY_SET.message }
        val parseNumbers = WinnerNumbers.parseNumbers(input)
        parseNumbers.value.forEach { number ->
            lottoDraw.addWinningNumber(WinnerNumber(number))
        }
    }

    fun pickBonusNumber(input: String) {
        check(lottoTickets.isNotEmpty()) { ErrorMessage.TICKETS_MUST_BE_PURCHASED_FIRST.message }
        check(lottoDraw.winningCount() == 6) { ErrorMessage.WINNING_NUMBERS_MUST_BE_SET_FIRST.message }
        check(!lottoDraw.hasBonus()) { ErrorMessage.BONUS_NUMBER_ALREADY_SET.message }
        val parseBounceNumber = BonusNumber.parseBonusNumber(input)
        lottoDraw.addBonusNumber(parseBounceNumber)
    }

    fun evaluateResults(): LottoResultDto {
        check(lottoTickets.isNotEmpty()) { ErrorMessage.TICKETS_MUST_BE_PURCHASED_FIRST.message }
        check(lottoDraw.isComplete()) { ErrorMessage.DRAW_MUST_BE_COMPLETE.message }
        val matchResults = lottoTickets.map { lotto ->
            lotto.evaluateMatches(lottoDraw) }
        val summary = LottoMatchResult(price)
        matchResults.forEach { lottoMatchResultDto -> summary.record(lottoMatchResultDto)}
        return summary.toResultDto()
    }
}