package lotto.controller

import lotto.view.InputView
import lotto.view.OutputView

class LottoGameController {

    fun start() {
        val purchaseAmount = getPurchaseAmount()
        // TODO: 로또 발행 및 다음 단계 구현
    }

    private fun getPurchaseAmount(): Int {
        while (true) {
            try {
                val input = InputView.readPurchaseAmount()
                return validatePurchaseAmount(input)
            } catch (e: IllegalArgumentException) {
                OutputView.printErrorMessage(e.message ?: "알 수 없는 에러가 발생했습니다.")
            }
        }
    }

    private fun validatePurchaseAmount(input: String): Int {
        val amount = input.toIntOrNull()
            ?: throw IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.")

        require(amount >= 1000) { "[ERROR] 구입 금액은 1,000원 이상이어야 합니다." }
        require(amount % 1000 == 0) { "[ERROR] 구입 금액은 1,000원 단위여야 합니다." }

        return amount
    }
}
