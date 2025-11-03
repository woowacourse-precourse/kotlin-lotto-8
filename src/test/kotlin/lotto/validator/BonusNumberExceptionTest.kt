package lotto.validator

import lotto.util.Parser
import lotto.util.TestConstants
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import org.junit.jupiter.api.Test

class BonusNumberExceptionTest {

    private val validator = InputValidator(Parser())

    @ParameterizedTest
    @MethodSource("provideValidBonusNumber")
    fun `잘못된 보너스 번호가 입력될 경우 예외가 발생한다`(input: String) {
        assertThrows<IllegalArgumentException> {
            validator.validateBonusNumber(input, TestConstants.TEST_WINNING_NUMBERS)
        }
    }

    @Test
    fun `당첨 번호와 중복일 경우 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            validator.validateBonusNumber(BONUS_NUMBER, TestConstants.TEST_WINNING_NUMBERS)
        }
    }

    private companion object {
        private const val BONUS_NUMBER = "3"

        @JvmStatic
        fun provideValidBonusNumber(): Stream<String> {
            return Stream.of(
                "",
                " ",
                "0",
                "-10",
                "5 ",
                "5a",
                "46"
            )
        }
    }
}


