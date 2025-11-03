package lotto

import lotto.domain.PurchaseAmountValidator
import lotto.view.InputView
import lotto.view.OutputView
import lotto.viewmodel.LottoViewModel

class LottoGame {
    private val lottoViewModel = LottoViewModel()

    fun run() {
        getPurchaseAmount()
        // TODO: 다음 기능 구현
    }

    private fun getPurchaseAmount() {
        while (true) {
            try {
                val input = InputView.readPurchaseAmount()
                val amount = PurchaseAmountValidator.validate(input)
                lottoViewModel.setPurchaseAmount(amount)
                break
            } catch (e: IllegalArgumentException) {
                OutputView.printErrorMessage(e.message ?: "알 수 없는 에러가 발생했습니다.")
            }
        }
    }
}
