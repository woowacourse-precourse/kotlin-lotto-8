package lotto

import camp.nextstep.edu.missionutils.Randoms

fun main() {
    println(REQUIRE_PRICE)
    val price = getPrice()

    val amount = price.getLottoAmount()

    println("${amount}개를 구매했습니다.")

    val lottos = amount.generateLottos()
    println(lottos.joinToString("\n"))
}

private fun getPrice(): Int = try {
    val price = InputUtil.readPrice()
    ValidateUtil.validatePrice(price)
    price
} catch (_: NumberFormatException) {
    Error.WRONG_PRICE.print()
    getPrice()
} catch (_: IllegalArgumentException) {
    Error.WRONG_PRICE.print()
    getPrice()
}

private fun Int.getLottoAmount() = this / 1000

private fun Int.generateLottos(): List<List<Int>> {
    val list = mutableListOf<List<Int>>()

    repeat(this) {
        list.add(generateLotto())
    }

    return list.toList()
}

private fun generateLotto() = Randoms.pickUniqueNumbersInRange(1, 45, 6).sorted()
