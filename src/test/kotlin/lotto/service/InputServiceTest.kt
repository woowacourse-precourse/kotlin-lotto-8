package lotto.service

import lotto.util.FakeInputPort
import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThat
import lotto.validator.InputValidator
import lotto.util.Parser

class InputServiceTest {
    @Test
    fun `입력 후 검증하여 파싱한 입력을 반한환다`() {

        // given
        val fakeInputPort = FakeInputPort(
            listOf(
                "8000", "1,2,3,4,5,6", "7"
            )
        )
        val inputValidator = InputValidator()
        val parser = Parser()
        val inputService = InputService(fakeInputPort, inputValidator, parser)

        // when
        val parseAmount = inputService.getPurchaseAmount()
        val parseWinning = inputService.getWinningNumbers()
        val parseBonus = inputService.getBonusNumber(parseWinning)

        // then
        assertThat(parseAmount.value).isEqualTo(8000L)
        assertThat(parseWinning).containsExactly(1,2,3,4,5,6)
        assertThat(parseBonus).isEqualTo(7)
    }
}
