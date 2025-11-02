package lotto

import camp.nextstep.edu.missionutils.Console

object ConsoleIO {
    fun readPurchaseMoney(): Int =
        read("구입금액을 입력해 주세요.") { InputValidator.purchaseMoneyInput(it) }

    fun readWinNumbers(): List<Int> =
        read("당첨 번호를 입력해 주세요.") { InputValidator.winNumbersInput(it) }

    fun readBonusNumber(winNumbers: List<Int>): Int =
        read("보너스 번호를 입력해 주세요.") { InputValidator.bonusNumberInput(it, winNumbers) }

    private fun <T> read(prompt: String, validator: (String) -> T): T {
        while (true) {
            println(prompt)
            val input = Console.readLine().trim()
            val result = runCatching { validator(input) }

            if (result.isSuccess) return result.getOrThrow()
            println(result.exceptionOrNull()?.message + "\n")
        }
    }

    fun printLottos(lottos: List<Lotto>) {
        println("\n${lottos.size}개를 구매했습니다.")

        lottos.forEach { println(it) }
        println()
    }

    fun printResult(game: LottoGame) {
        println("\n당첨 통계\n---")

        LottoRank.entries.filter { it != LottoRank.NOTHING }.reversed()
            .forEach { println("${it.desc} - ${game.rankCount[it] ?: 0}개") }

        val rate = ProfitCalculator.calculate(game.rankCount, game.lottos.size)
        println("총 수익률은 ${"%.1f".format(rate)}%입니다.")
    }
}