package lotto.controller

import lotto.domain.Lotto
import lotto.domain.WinningLotto
import lotto.service.LottoService
import lotto.view.GuidanceMessage
import lotto.view.InputValidator
import lotto.view.LottoView

class LottoController(
    private val lottoView: LottoView,
    private val lottoService: LottoService
) {
    fun run() {
        val lottoNumbers = createLottoNumbers()
        lottoView.printMyLottoNumbers(lottoNumbers)

        val winningLotto = createWinningLotto()
        val lottoResult = lottoService.calLottoNumbers(lottoNumbers, winningLotto)
        lottoView.printMyWinningLotto(lottoResult)
        lottoView.printMyRateReturn(lottoResult)
    }

    private fun createLottoNumbers(): List<Lotto> {
        try {
            lottoView.printGuidanceMessage(GuidanceMessage.LottoAmount)
            val input = lottoView.getLottoInput()
            val amount = InputValidator.parseAmountInput(input)
            return lottoService.buyLotto(amount)
        } catch (e: IllegalArgumentException) {
            println(e.message)
            return createLottoNumbers()
        }
    }

    private fun createWinningNumbers(): Lotto {
        try {
            lottoView.printGuidanceMessage(GuidanceMessage.WinningLottoNumbers)
            val input = lottoView.getLottoInput()
            val winningLotto = InputValidator.parseNumbersInput(input)
            return Lotto(winningLotto)
        } catch (e: IllegalArgumentException) {
            println(e.message)
            return createWinningNumbers()
        }
    }

    private fun createBonusNumber(): Int {
        try {
            lottoView.printGuidanceMessage(GuidanceMessage.BonusLottoNumber)
            val input = lottoView.getLottoInput()
            return InputValidator.parseNumberInput(input)
        } catch (e: IllegalArgumentException) {
            println(e.message)
            return createBonusNumber()
        }
    }

    private fun createWinningLotto(): WinningLotto {
        try {
            val winningNumbers = createWinningNumbers()
            val bonusNumber = createBonusNumber()

            return WinningLotto(winningNumbers, bonusNumber)
        } catch (e: IllegalStateException) {
            println(e.message)
            return createWinningLotto()
        } catch (e: IllegalArgumentException) {
            println(e.message)
            return createWinningLotto()
        }
    }
}