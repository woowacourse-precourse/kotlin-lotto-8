package lotto.port

interface InputPort {
    fun readPurchaseAmountInput(): String
    fun readWinningNumbersInput(): String
    fun readBonusNumberInput(): String
}