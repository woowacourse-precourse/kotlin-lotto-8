package lotto

import camp.nextstep.edu.missionutils.Console
import camp.nextstep.edu.missionutils.Randoms
import kotlin.math.round
import java.text.DecimalFormat

private const val LOTTO_PRICE_UNIT = 1000

fun main() {
    val purchaseAmount = readPurchaseAmount()
    val lottos = generateLottos(purchaseAmount)

    printLottos(lottos)

    val winningNumbers = readWinningNumbers()
    val winningLotto = Lotto(winningNumbers)

    val bonusNumber = readBonusNumber(winningLotto)

    val statistics = calculateStatistics(lottos, winningNumbers, bonusNumber)

    val profitRate = calculateProfitRate(statistics, purchaseAmount)

    printFinalResults(statistics, profitRate)

}

private fun printFinalResults(statistics: Map<Rank, Int>, profitRate: Double) {
    println("\n당첨 통계")
    println("---")

    val ranksToPrint = Rank.values()
        .filter { it != Rank.MISS }
        .sortedBy { it.prizeMoney }

    for (rank in ranksToPrint) {
        val count = statistics.getOrDefault(rank, 0)
        println(formatRankMessage(rank, count))
    }

    val formatter = DecimalFormat("#,##0.0")
    println("총 수익률은 ${formatter.format(profitRate)}%입니다.")
}

private fun formatRankMessage(rank: Rank, count: Int): String {
    val prizeFormatter = DecimalFormat("#,###")
    val prizeMoney = prizeFormatter.format(rank.prizeMoney)

    val matchMessage = when (rank) {
        Rank.SECOND -> "5개 일치, 보너스 볼 일치"
        Rank.THIRD -> "5개 일치"
        else -> "${rank.matchCount}개 일치"
    }

    return "$matchMessage (${prizeMoney}원) - ${count}개"
}

internal fun calculateProfitRate(statistics: Map<Rank, Int>, purchaseAmount: Int): Double {
    val totalPrize = statistics.map { (rank, count) ->
        rank.prizeMoney * count
    }.sum()

    if (purchaseAmount == 0) return 0.0

    val rate = (totalPrize.toDouble() / purchaseAmount.toDouble()) * 100.0

    return round(rate * 10.0) / 10.0
}

internal fun calculateStatistics(
    lottos: List<Lotto>,
    winningNumbers: List<Int>,
    bonusNumber: Int
): Map<Rank, Int> {
    val statistics = Rank.values().associateWith { 0 }.toMutableMap()

    for (lotto in lottos) {
        val matchCount = lotto.countMatches(winningNumbers)
        val bonusMatch = lotto.contains(bonusNumber)
        val rank = Rank.valueOf(matchCount, bonusMatch)

        statistics[rank] = statistics.getOrDefault(rank, 0) + 1
    }
    return statistics
}

private fun readBonusNumber(winningLotto: Lotto): Int {
    println("\n보너스 번호를 입력해 주세요.")
    while (true) {
        try {
            val input = Console.readLine()
            val bonusNumber = validateBonusNumber(input, winningLotto)
            return bonusNumber
        } catch (e: IllegalArgumentException) {
            println(e.message)
        }
    }
}

internal fun validateBonusNumber(input: String?, winningLotto: Lotto): Int {
    require(!input.isNullOrBlank()) { "[ERROR] 보너스 번호는 비어있을 수 없습니다." }

    val number = parseNumber(input)

    require(number in 1..45) { "[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다." }

    require(!winningLotto.contains(number)) { "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다." }

    return number
}

private fun readWinningNumbers(): List<Int> {
    println("\n당첨 번호를 입력해 주세요.")
    while (true) {
        try {
            val input = Console.readLine()
            val winningNumbers = validateWinningNumbers(input)
            return winningNumbers
        } catch (e: IllegalArgumentException) {
            println(e.message)
        }
    }
}

internal fun validateWinningNumbers(input: String?): List<Int> {
    require(!input.isNullOrBlank()) { "[ERROR] 당첨 번호는 비어있을 수 없습니다." }

    val numbers = input.split(",").map { parseNumber(it) }

    require(numbers.size == 6) { "[ERROR] 당첨 번호는 6개여야 합니다." }

    require(numbers.toSet().size == numbers.size) { "[ERROR] 당첨 번호는 중복될 수 없습니다." }

    for (number in numbers) {
        require(number in 1..45) {
            "[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다."
        }
    }

    return numbers
}

private fun parseNumber(s: String): Int {
    return s.trim().toIntOrNull()
        ?: throw IllegalArgumentException("[ERROR] 당첨 번호는 숫자여야 합니다.")
}

internal fun printLottos(lottos: List<Lotto>) {
    println("\n${lottos.size}개를 구매했습니다.")

    for (lotto in lottos) {
        println(formatLottoNumbers(lotto))
    }
}

internal fun formatLottoNumbers(lotto: Lotto): String {
    return lotto.getSortedNumbers().joinToString(", ", "[", "]")
}

internal fun generateLottos(purchaseAmount: Int): List<Lotto> {
    val lottoCount = purchaseAmount / LOTTO_PRICE_UNIT
    val lottos = mutableListOf<Lotto>()
    repeat(lottoCount) {
        lottos.add(createSingleLotto())
    }

    return lottos
}

private fun createSingleLotto(): Lotto {
    val numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6)
    return Lotto(numbers)
}

private fun readPurchaseAmount(): Int {
    println("구입금액을 입력해 주세요.")
    while (true) {
        try {
            val input = Console.readLine()
            val amount = validatePurchaseAmount(input)
            return amount

        } catch (e: IllegalArgumentException) {
            println(e.message)
        }

    }
}

internal fun validatePurchaseAmount(input: String?): Int {
    require(!input.isNullOrBlank()) { "[ERROR] 구입금액이 비어있습니다." }

    val amount = input.toIntOrNull()
        ?: throw IllegalArgumentException("[ERROR] 구입금액은 숫자여야 합니다.")

    require(amount > 0) { "[ERROR] 구입금액은 0보다 커야 합니다." }

    require(amount % LOTTO_PRICE_UNIT == 0) {
        "[ERROR] 구입금액은 ${LOTTO_PRICE_UNIT}원 단위여야 합니다."
    }

    return amount
}