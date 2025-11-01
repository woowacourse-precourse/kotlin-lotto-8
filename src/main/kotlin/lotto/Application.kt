package lotto

fun main() {
    val lottoGame = LottoGame()
    lottoGame.run()
}

class LottoGame {
    private val lottoMachine = LottoMachine()

    fun run() {
        val purchaseAmount = InputView.readPurchaseAmount()
        val lottos = lottoMachine.purchase(purchaseAmount)
        OutputView.printPurchasedLottos(lottos)

        val winningLotto = InputView.readWinningNumbers()
        val bonusNumber = InputView.readBonusNumber()
        val winningNumbers = WinningNumbers(winningLotto, bonusNumber)

        val result = LottoResult(lottos, winningNumbers)
        OutputView.printStatistics(result, purchaseAmount)
    }
}
