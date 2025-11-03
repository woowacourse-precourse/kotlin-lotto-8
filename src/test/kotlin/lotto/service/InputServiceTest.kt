package lotto.service

import lotto.util.FakeInputPort
import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThat
import lotto.validator.InputValidator
import lotto.util.Parser
import lotto.util.TestConstants

class InputServiceTest {
    @Test
    fun `입력 후 검증하여 파싱한 입력을 반한환다`() {

        // given
        val fakeInputPort = FakeInputPort(
            listOf(
                TestConstants.TEST_PURCHASE_AMOUNT_STRING,
                TestConstants.TEST_WINNING_NUMBER_STRING,
                TestConstants.TEST_BONUS_NUMBER_STRING
            )
        )
        val parser = Parser()
        val inputValidator = InputValidator(parser)
        val inputService = InputService(fakeInputPort, inputValidator, parser)

        // when
        val parseAmount = inputService.getPurchaseAmount()
        val parseWinning = inputService.getWinningNumbers()
        val parseBonus = inputService.getBonusNumber(parseWinning)

        // then
        assertThat(parseAmount.value).isEqualTo(TestConstants.TEST_PURCHASE_AMOUNT)
        assertThat(parseWinning).containsExactlyElementsOf(TestConstants.TEST_WINNING_NUMBERS)
        assertThat(parseBonus).isEqualTo(TestConstants.TEST_BONUS_NUMBER)
    }
}
