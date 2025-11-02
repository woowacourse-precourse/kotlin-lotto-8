package lotto.view

import lotto.Lotto
import lotto.model.Rank

object OutputView {
    fun printPriceInputMessage() {
        println("구입금액을 입력해 주세요.")
    }

    fun printPurchasedLottos(lottos: List<Lotto>) {
        println("${lottos.size}개를 구매했습니다.")
        lottos.forEach { it.printLotto() }
    }

    fun printWinningNumberInputMessage() {
        println("당첨 번호를 입력해 주세요.")
    }

    fun printBonusNumberInputMessage() {
        println("보너스 번호를 입력해 주세요.")
    }

    fun printMatchResult(result: Map<Rank, Int>) {
        println("당첨 통계")
        println("---")
        Rank.ranks().forEach { rank ->
            val count = result[rank] ?: 0
            println("${rank.description} - ${count}개")
        }
    }

    fun printRateOfReturn(rate: Double) {
        println("총 수익률은 ${"%.1f".format(rate)}%입니다.")
    }
}