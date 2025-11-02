package lotto

fun main() {
    println(REQUIRE_PRICE)
    val price = getPrice()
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

