package lotto

import camp.nextstep.edu.missionutils.Console

// --- 입력 함수 ---
private fun getValidMoney(): Int { // 'Vaild' -> 'Valid'
    try {
        println(LottoMessages.PROMPT_PURCHASE_AMOUNT) // 1. 상수 사용
        val input = Console.readLine()
        return MoneyValidator.validate(input)

    } catch (e: IllegalArgumentException) {
        println(e.message)
        return getValidMoney()
    }
}

private fun getValidWinningNumber(): Lotto { // 'Vaild' -> 'Valid'
    try {
        println(LottoMessages.PROMPT_WINNING_NUMBER) // 2. 상수 사용
        val input = Console.readLine()
        return WinningNumberValidator.validate(input)

    } catch (e: IllegalArgumentException) {
        println(e.message)
        return getValidWinningNumber()
    }
}

private fun getValidBonusNumber(winningLotto: Lotto): Int { // 'Vaild' -> 'Valid'
    try {
        println(LottoMessages.PROMPT_BONUS_NUMBER) // 3. 상수 사용
        val input = Console.readLine()
        return BonusNumberValidator.validate(input, winningLotto)

    } catch (e: IllegalArgumentException) {
        println(e.message)
        return getValidBonusNumber(winningLotto)
    }
}

// --- 출력 함수 ---
private fun printPurchasedLottos(lottos: List<Lotto>) {
    lottos.forEach { lotto -> printSingleLotto(lotto) }
}

private fun printSingleLotto(lotto: Lotto) {
    val numbers = lotto.getNumbers() // 'var' -> 'val' (스타일 수정)

    val formattedNumbers = numbers.sorted().joinToString(
        prefix = LottoMessages.LOTTO_PREFIX,       // 4. 상수 사용
        separator = LottoMessages.LOTTO_SEPARATOR, // 5. 상수 사용
        postfix = LottoMessages.LOTTO_POSTFIX      // 6. 상수 사용
    )
    println(formattedNumbers)
}

private fun printStatistics(stats: Map<Rank, Int>, profitRate: Double) {
    println(LottoMessages.STATISTICS_HEADER) // 7. 상수 사용
    printRankDetails(stats)
    // 8. format string 사용
    println(String.format(LottoMessages.PROFIT_RATE_FORMAT, profitRate))
}

private fun printRankDetails(stats: Map<Rank, Int>) {
    val ranksToPrint = listOf(Rank.FIFTH, Rank.FOURTH, Rank.THIRD, Rank.SECOND, Rank.FIRST)
    ranksToPrint.forEach { rank ->
        printSingleRank(stats, rank)
    }
}

private fun printSingleRank(stats: Map<Rank, Int>, rank: Rank) {
    val count = stats[rank] ?: 0
    val prize = String.format("%,d", rank.prizeMoney)

    val matchMessage = when (rank) {
        // 9. 상수 사용
        Rank.SECOND -> LottoMessages.RANK_SECOND_MATCH
        // 10. format string 사용
        else -> String.format(LottoMessages.RANK_DEFAULT_MATCH_FORMAT, rank.matchCount)
    }
    // 11. format string 사용
    println(String.format(LottoMessages.RANK_OUTPUT_FORMAT, matchMessage, prize, count))
}

// --- 메인 함수 ---
fun main() {
    // TODO: 프로그램 구현
    val money = getValidMoney()
    val lottoCount = money / Lotto.LOTTO_PRICE
    println(String.format(LottoMessages.PURCHASE_COUNT_FORMAT, lottoCount))

    val myLottos = LottoPublisher.publish(lottoCount)
    printPurchasedLottos(myLottos)

    val winningLotto = getValidWinningNumber()
    val bonusNumber = getValidBonusNumber(winningLotto)

    val stats = LottoResultCalculator.calculateStatistics(myLottos, winningLotto, bonusNumber)
    val profitRate = LottoResultCalculator.calculateProfitRate(stats, money)
    printStatistics(stats, profitRate)
}
