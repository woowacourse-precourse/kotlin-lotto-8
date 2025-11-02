package lotto.util

import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThat

class ParserTest {
    private val fakeInput = FakeInputPort(
        listOf(
            PURCHASE_AMOUNT_STRING,
            WINNING_NUMBER_STRING,
            BONUS_NUMBER_STRING
        )
    )

    @Test
    fun `구입 금액을 정수로 변환한다`() {
        // given
        val parse = Parser()

        // when
        val amountInput = fakeInput.readPurchaseAmountInput()
        val result = parse.parseNumber(amountInput)

        // then
        assertThat(result).isEqualTo(PURCHASE_AMOUNT_NUMBER)
    }

    @Test
    fun `당첨 번호를 정수 리스트로 변환한다`() {
        // given
        val parse = Parser()

        // when
        val winningInput = fakeInput.readWinningNumbersInput()
        val result = parse.parseWinningNumber(winningInput)

        // then
        assertThat(result).isEqualTo(WINNING_NUMBER)
    }

    @Test
    fun `보너스 번호 정수로 변환한다`() {
        // given
        val parse = Parser()

        // when
        val winningInput = fakeInput.readBonusNumberInput()
        val result = parse.parseNumber(winningInput)

        // then
        assertThat(result).isEqualTo(BONUS_NUMBER)
    }


    companion object {
        private const val PURCHASE_AMOUNT_STRING = "8000"
        private const val PURCHASE_AMOUNT_NUMBER = 8000
        private const val WINNING_NUMBER_STRING = "1,2,3,4,5,6"
        private val WINNING_NUMBER = listOf(1, 2, 3, 4, 5, 6)
        private const val BONUS_NUMBER_STRING = "7"
        private const val BONUS_NUMBER = 7
    }
}
