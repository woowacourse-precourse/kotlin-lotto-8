package lotto

object InputView {
    fun readPurchaseAmount(): Int {
        println("구입금액을 입력해 주세요.")
        val price = readLine()?.toIntOrNull() ?: throw IllegalArgumentException(ErrorMessage.OUT_OF_RANGE)
        require(price % 1000 == 0) { ErrorMessage.INVALID_AMOUNT }
        return price
    }

    fun readWinningNumbers(): List<Int> {
        println("당첨 번호를 입력해 주세요.")
        return readLine()!!.split(",").map { it.trim().toInt() }
    }

    fun readBonusNumber(): Int {
        println("보너스 번호를 입력해 주세요.")
        return readLine()!!.trim().toInt()
    }
}
