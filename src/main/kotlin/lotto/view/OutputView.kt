package lotto.view

import lotto.domain.dto.LottoResultDto
import lotto.domain.dto.LottoTicketDto
import lotto.domain.lotto.LottoTickets
import lotto.view.UiText.PROMPT_BONUS_NUMBER
import lotto.view.UiText.PROMPT_PURCHASE_AMOUNT
import lotto.view.UiText.PROMPT_WINNING_NUMBERS
import lotto.view.UiText.WINNING_STATS_SECTION

object OutputView {
    fun printPurchaseAmountPrompt() {
        println(PROMPT_PURCHASE_AMOUNT)
    }

    fun printProductAmountPrompt(lottoTickets: List<LottoTicketDto>) {
        println()
        println("${lottoTickets.size}개를 구매했습니다.")
        lottoTickets.forEach { it ->
            println(it.ticketNumber)
        }
    }

    fun printWinningNumbers() {
        println()
        println(PROMPT_WINNING_NUMBERS)
    }

    fun printBonusNumber() {
        println()
        println(PROMPT_BONUS_NUMBER)
    }

    fun printWinningStatsSection() {
        println()
        println(WINNING_STATS_SECTION)
    }

    fun printWinnerSection(lottoResultDto: LottoResultDto) {
        val report = listOf(
            ReportTemplate.LINE.format(3, 5_000, lottoResultDto.list[0]),
            ReportTemplate.LINE.format(4, 50_000, lottoResultDto.list[1]),
            ReportTemplate.LINE.format(5, 1_500_000, lottoResultDto.list[2]),
            ReportTemplate.LINE_WITH_BONUS.format(30_000_000, lottoResultDto.list[3]),
            ReportTemplate.LINE.format(6, 2_000_000_000, lottoResultDto.list[4]),
            ReportTemplate.TOTAL_ROI.format(java.text.DecimalFormat("0.##").format(lottoResultDto.payoutRate))
        ).joinToString("\n")
        println(report)
    }

}