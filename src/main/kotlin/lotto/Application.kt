package lotto

fun main() {
    println("구입금액을 입력해 주세요.")
    val purchase = Purchase()
    val amount = purchase.getPurchaseAmount()
    val count = purchase.calculateCount(amount)

    println("${count}개를 구매했습니다.")
    println()

    val lottoMachine = LottoMachine()
    val lottos = lottoMachine.generateLottos(count)
    lottos.forEach { println(it.numbersList) }
    println()

    val winningInput = WinningNumberInput()

    println("당첨 번호를 입력해 주세요.")
    val winningNumbers = winningInput.getWinningNumbers()
    println()

    println("보너스 번호를 입력해 주세요.")
    val bonusNumber = winningInput.getBonusNumber(winningNumbers)

    val lottoResult = LottoResult()
    val resultMap = lottoResult.calculate(lottos, winningNumbers, bonusNumber)

    ResultPrinter.printStatistics(resultMap, spent = count * 1000)
}