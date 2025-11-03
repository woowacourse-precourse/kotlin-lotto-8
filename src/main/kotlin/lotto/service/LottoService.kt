package lotto.service

import lotto.domain.NumbersProvider
import lotto.domain.Price
import lotto.domain.RandomNumberProvider
import lotto.domain.dto.LottoResultDto
import lotto.domain.dto.LottoTicketDto
import lotto.domain.lotto.Lotto

import lotto.domain.lotto.LottoNumberGenerator
import lotto.domain.result.BonusNumber
import lotto.domain.result.LottoMatchResult
import lotto.domain.result.LottoDraw
import lotto.domain.result.WinnerNumber
import lotto.domain.result.WinnerNumbers

class LottoService(private val price: Price, private val lottoNumberGenerator: LottoNumberGenerator) {

    private val lottoTickets = mutableListOf<Lotto>()

    private val lottoDraw = LottoDraw()

    fun purchaseLottoTickets(): List<LottoTicketDto> {
        val generateTickets = lottoNumberGenerator.generateTickets(price)
        generateTickets.forEach { ticketNumber -> lottoTickets.add(Lotto(ticketNumber)) }
        return generateTickets.map { ticket -> LottoTicketDto(ticket) }
    }


    fun pickWinnerNumbers(input: String) {
        val parseNumbers = WinnerNumbers.parseNumbers(input)
        parseNumbers.value.forEach { number ->
            lottoDraw.addWinningNumber(WinnerNumber(number))
        }
    }

    fun pickBonusNumber(input: String) {
        val parseBounceNumber = BonusNumber.parseBonusNumber(input)
        lottoDraw.addBonusNumber(parseBounceNumber)
    }

    fun evaluateResults(): LottoResultDto {
        if(lottoTickets.isEmpty()) {
            throw IllegalStateException("에러발생")
        }
        val matchResults = lottoTickets.map { lotto ->
            lotto.evaluateMatches(lottoDraw) }
        val summary = LottoMatchResult(price)
        matchResults.forEach { lottoMatchResultDto -> summary.record(lottoMatchResultDto)}
        return summary.toResultDto()
    }
}