package lotto

import camp.nextstep.edu.missionutils.Console
import camp.nextstep.edu.missionutils.Randoms

private const val LOTTO_PRICE_UNIT = 1000

fun main() {
    val purchaseAmount = readPurchaseAmount()
    val lottos = generateLottos(purchaseAmount)

    printLottos(lottos)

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