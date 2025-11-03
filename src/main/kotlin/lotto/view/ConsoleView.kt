package lotto.view

import camp.nextstep.edu.missionutils.Console
import lotto.dto.StatisticsRow

class ConsoleView() : View {
    override fun readPurchaseAmount(): String {
        printPrompt(PROMPT_PURCHASE_AMOUNT)

        return Console.readLine()
    }

    override fun readWinningNumbers(): String {
        printPrompt(PROMPT_WINNING_NUMBERS)

        return Console.readLine()
    }

    override fun readBonusNumber(): String {
        printPrompt(PROMPT_BONUS_NUMBER)

        return Console.readLine()
    }

    override fun printLottoCount(count: Int) = println(FORMAT_PURCHASE_COUNT.format(count))

    override fun printLottos(lottos: List<List<Int>>) = lottos.forEach { lotto ->
        println(lotto)
    }

    override fun printStatistics(rows: List<StatisticsRow>) {
        println(STATISTICS_HEADER)
        println(STATISTICS_DIVIDER)

        rows.forEach { row ->
            val formattedPrize = FORMAT_CURRENCY.format(row.prize)

            println(FORMAT_STATISTICS_ROW.format(row.description, formattedPrize, row.count))
        }
    }

    override fun printReturnRate(rate: Double) = println(FORMAT_RETURN_RATE.format(rate))

    override fun printError(error: String) = println("$ERROR_PREFIX error")

    private fun printPrompt(prompt: String) = println(prompt)

    companion object {
        private const val ERROR_PREFIX = "[ERROR]"
        private const val PROMPT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요."
        private const val PROMPT_WINNING_NUMBERS = "당첨 번호를 입력해 주세요."
        private const val PROMPT_BONUS_NUMBER = "보너스 번호를 입력해 주세요."
        private const val FORMAT_PURCHASE_COUNT = "\n%d개를 구매했습니다."
        private const val STATISTICS_HEADER = "\n당첨 통계"
        private const val STATISTICS_DIVIDER = "---"
        private const val FORMAT_RETURN_RATE = "총 수익률은 %.1f%%입니다."
        private const val FORMAT_CURRENCY = "%,d"
        private const val FORMAT_STATISTICS_ROW = "%s (%s원) - %d개"
    }
}
