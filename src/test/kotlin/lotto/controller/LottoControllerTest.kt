package lotto.controller

import lotto.service.InputService
import lotto.service.LottoService
import lotto.util.FakeInputPort
import lotto.util.FakeLottoNumberGenerator
import lotto.util.FakeOutputPort
import lotto.util.Parser
import lotto.util.TestConstants
import lotto.validator.InputValidator
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoControllerTest {

    @Test
    fun `로또 게임 전체 실행 테스트`() {

        // given
        val fakeInputPort = FakeInputPort(
            listOf(
                TestConstants.TEST_PURCHASE_AMOUNT_STRING,
                TestConstants.TEST_WINNING_NUMBER_STRING,
                TestConstants.TEST_BONUS_NUMBER_STRING
            )
        )
        val fakeOutputPort = FakeOutputPort()
        val fakeLottoNumberGenerator = FakeLottoNumberGenerator(
            (START..END).map { TEST_FAKE_LOTTO }
        )

        val inputService = InputService(fakeInputPort, InputValidator(Parser()), Parser())
        val lottoService = LottoService(fakeLottoNumberGenerator)
        val controller = LottoController(inputService, lottoService, fakeOutputPort)

        val expectedOutput = listOf(
            "구입금액을 입력해 주세요.",
            "",
            "6개를 구매했습니다.",
            "[1, 2, 3, 10, 11, 12]",
            "[1, 2, 3, 10, 11, 12]",
            "[1, 2, 3, 10, 11, 12]",
            "[1, 2, 3, 10, 11, 12]",
            "[1, 2, 3, 10, 11, 12]",
            "[1, 2, 3, 10, 11, 12]",
            "",
            "당첨 번호를 입력해 주세요.",
            "",
            "보너스 번호를 입력해 주세요.",
            "",
            "당첨 통계",
            "---",
            "3개 일치 (5,000원) - 6개",
            "4개 일치 (50,000원) - 0개",
            "5개 일치 (1,500,000원) - 0개",
            "5개 일치, 보너스 볼 일치 (30,000,000원) - 0개",
            "6개 일치 (2,000,000,000원) - 0개",
            "총 수익률은 500.0%입니다."
        ).joinToString("\n")


        // when
        controller.run()

        // then
        val actualOutput = fakeOutputPort.getOutput().trim()
        assertThat(actualOutput).isEqualTo(expectedOutput)
    }

    private companion object {
        private val TEST_FAKE_LOTTO = listOf(1, 2, 3, 10, 11, 12)
        private const val START = 1
        private const val END = 6
    }
}
