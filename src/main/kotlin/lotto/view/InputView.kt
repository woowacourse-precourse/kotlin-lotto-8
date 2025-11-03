package lotto.view

import camp.nextstep.edu.missionutils.Console

object InputView {
    private const val PURCHASE_AMOUNT_PROMPT = "구입금액을 입력해 주세요."

    fun readPurchaseAmount(): String {
        println(PURCHASE_AMOUNT_PROMPT)
        return Console.readLine()
    }
}
