package lotto

fun main() {
    val purchaseMoney = ConsoleIO.readPurchaseMoney()

    val count = purchaseMoney / Lotto.PRICE
    val lottos = LottoGenerator.generate(count)

    ConsoleIO.printLottos(lottos)

    val winNumbers = ConsoleIO.readWinNumbers()
    println()
    val bonus = ConsoleIO.readBonusNumber(winNumbers)

    val game = LottoGame(lottos, Lotto(winNumbers), bonus)
    ConsoleIO.printResult(game)
}