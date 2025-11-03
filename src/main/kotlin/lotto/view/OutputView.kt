package lotto.view

import lotto.domain.Lotto
import lotto.util.ERROR_PREFIX

object OutputView {
    private const val PURCHASE_COUNT_MESSAGE = "%d개를 구매했습니다."

    fun printErrorMessage(message: String) = println("$ERROR_PREFIX$message")

    fun printLottos(lottos: List<Lotto>) {
        println(PURCHASE_COUNT_MESSAGE.format(lottos.size))
        lottos.forEach { lotto ->
            println(lotto)
        }
        println()
    }
}
