package lotto.util

import lotto.port.InputPort

class FakeInputPort(private val inputs: List<String>) : InputPort {
    override fun readPurchaseAmountInput(): String {
        return inputs[PURCHASE_AMOUNT_INDEX]
    }

    override fun readWinningNumbersInput(): String {
        return inputs[WINNING_NUMBER_INDEX]
    }

    override fun readBonusNumberInput(): String {
        return inputs[BONUS_NUMBER_INDEX]
    }

    private companion object {
        private const val PURCHASE_AMOUNT_INDEX = 0
        private const val WINNING_NUMBER_INDEX = 1
        private const val BONUS_NUMBER_INDEX = 2
    }
}