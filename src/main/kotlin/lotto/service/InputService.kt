package lotto.service

import lotto.port.InputPort
import lotto.validator.InputValidator
import lotto.util.Parser
import lotto.domain.PurchaseAmount
import lotto.util.OutputMessage

class InputService(
    private val inputPort: InputPort,
    private val validator: InputValidator,
    private val parser: Parser
) {
    fun getPurchaseAmount(): PurchaseAmount {
        while (true) {
            try {
                val input = inputPort.readPurchaseAmountInput()
                validator.validatePurchaseAmount(input)
                return PurchaseAmount(input.toLong())
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    fun getWinningNumbers(): List<Int> {
        while (true) {
            try {
                val input = inputPort.readWinningNumbersInput()
                validator.validateWinningNumbers(input)
                return parser.parseWinningNumber(input)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    fun getBonusNumber(winningNumbers: List<Int>): Int {
        while (true) {
            try {
                val input = inputPort.readBonusNumberInput()
                validator.validateBonusNumber(input, winningNumbers)
                return parser.parseNumber(input)
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}