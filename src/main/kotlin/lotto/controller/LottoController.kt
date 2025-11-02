package lotto.controller

import camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange
import lotto.constant.LottoConstants.LOTTO_MAX_NUMBER
import lotto.constant.LottoConstants.LOTTO_MIN_NUMBER
import lotto.constant.LottoConstants.LOTTO_NUMBER_COUNT
import lotto.domain.Lotto
import lotto.domain.Money
import lotto.domain.WinningNumbers
import lotto.service.ResultCalculator
import lotto.util.ParserUtil
import lotto.util.RetryUtil
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {

    fun run() {
        val lottos = buyAndGenerateLottos()
        val winningNumbers = inputWinningNumbers()

        val result = ResultCalculator.calculateResult(lottos, winningNumbers)
        OutputView.showResult(result)
    }

    private fun buyAndGenerateLottos(): List<Lotto> {
        val buyPrice = RetryUtil.retrySuccess {
            val input = InputView.inputBuyPrice()
            Money(ParserUtil.parseToInt(input))
        }

        val count = buyPrice.getLottoCount()
        OutputView.showBuyCount(count)

        val lottos: List<Lotto> = List(count) {
            val lottoNumbers = pickUniqueNumbersInRange(
                LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER, LOTTO_NUMBER_COUNT
            )
            Lotto(lottoNumbers)
        }
        OutputView.showLottoNumber(lottos)
        return lottos
    }

    private fun inputWinningNumbers(): WinningNumbers {
        val winnerNumber = RetryUtil.retrySuccess {
            val input = InputView.inputLottoNumbers()
            ParserUtil.parseLottoNumbers(input)
        }
        val bonusNumber = RetryUtil.retrySuccess {
            ParserUtil.parseToInt(InputView.inputBonusNumber())
        }
        return WinningNumbers(winnerNumber, bonusNumber)
    }
}