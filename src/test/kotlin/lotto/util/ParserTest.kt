package lotto.util

import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThat

class ParserTest {
    private val fakeInput = FakeInputPort(
        listOf(
            TestConstants.TEST_PURCHASE_AMOUNT_STRING,
            TestConstants.TEST_WINNING_NUMBER_STRING,
            TestConstants.TEST_BONUS_NUMBER_STRING
        )
    )

    @Test
    fun `당첨 번호를 정수 리스트로 변환한다`() {
        // given
        val parse = Parser()

        // when
        val winningInput = fakeInput.readWinningNumbersInput()
        val result = parse.parseWinningNumber(winningInput)

        // then
        assertThat(result).isEqualTo(TestConstants.TEST_WINNING_NUMBERS)
    }

    @Test
    fun `보너스 번호 정수로 변환한다`() {
        // given
        val parse = Parser()

        // when
        val winningInput = fakeInput.readBonusNumberInput()
        val result = parse.parseNumber(winningInput)

        // then
        assertThat(result).isEqualTo(TestConstants.TEST_BONUS_NUMBER)
    }
}
