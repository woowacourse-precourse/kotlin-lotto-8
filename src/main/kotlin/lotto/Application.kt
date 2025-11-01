package lotto

fun main() {
    val lottoGame = LottoGame()
    lottoGame.play()
}

class LottoGame {
    private val lottoMachine = LottoMachine()

    fun play() {
        val purchaseAmount = readPurchaseAmountWithRetry()
        val lottos = lottoMachine.purchaseLottos(purchaseAmount)
        OutputView.printLottos(lottos)

        val winningLotto = createWinningLottoWithRetry()
        val result = LottoResult(lottos, winningLotto)
        OutputView.printResults(result, purchaseAmount)
    }

    private fun readPurchaseAmountWithRetry(): Int {
        return retryOnException { InputView.readPurchaseAmount() }
    }

    private fun createWinningLottoWithRetry(): WinningLotto {
        val winningNumbers = readWinningNumbersWithRetry()
        val bonusNumber = readBonusNumberWithRetry(winningNumbers)
        return WinningLotto(Lotto(winningNumbers), bonusNumber)
    }

    private fun readWinningNumbersWithRetry(): List<Int> {
        return retryOnException {
            val numbers = InputView.readWinningNumbers()
            Lotto(numbers)
            numbers
        }
    }

    private fun readBonusNumberWithRetry(winningNumbers: List<Int>): Int {
        return retryOnException {
            val bonus = InputView.readBonusNumber()
            validateBonusNumber(bonus, winningNumbers)
            bonus
        }
    }

    private fun validateBonusNumber(bonusNumber: Int, winningNumbers: List<Int>) {
        require(bonusNumber in 1..45) { "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다." }
        require(bonusNumber !in winningNumbers) { "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다." }
    }

    private fun <T> retryOnException(action: () -> T): T {
        while (true) {
            try {
                return action()
            } catch (e: IllegalArgumentException) {
                OutputView.printError(e.message ?: "[ERROR] 잘못된 입력입니다.")
            }
        }
    }
}
