package lotto

import camp.nextstep.edu.missionutils.Randoms

fun main() {
    val purchaseAmount = try {
        InputView.readPurchaseAmount()
    } catch (e: IllegalArgumentException) {
        println(e.message)
        return
    }

    val ticketCount = purchaseAmount / 1000
    val tickets = List(ticketCount) {
        Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6))
    }
    OutputView.showTickets(tickets)

    val winningNumbers = InputView.readWinningNumbers()
    val bonusNumber = InputView.readBonusNumber()

    val results = tickets.map { lotto ->
        val matched = lotto.matchCount(winningNumbers)
        val hasBonus = lotto.hasBonus(bonusNumber)
        getLottoRank(matched, hasBonus)
    }

    OutputView.showResult(results, purchaseAmount)
}

enum class LottoWinning(
    val matchCount: Int,
    val prize: Int,
    val matchBonus: Boolean = false
) {
    FIRST(6, 2_000_000_000),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000),
    FOURTH(4, 50_000),
    FIFTH(3, 5_000),
    NONE(0, 0);
}

fun getLottoRank(matchCount: Int, hasBonus: Boolean): LottoWinning {
    return when {
        matchCount == 6 -> LottoWinning.FIRST
        matchCount == 5 && hasBonus -> LottoWinning.SECOND
        matchCount == 5 -> LottoWinning.THIRD
        matchCount == 4 -> LottoWinning.FOURTH
        matchCount == 3 -> LottoWinning.FIFTH
        else -> LottoWinning.NONE
    }
}



