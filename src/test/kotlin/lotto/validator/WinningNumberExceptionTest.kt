package lotto.validator

import lotto.util.Parser
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class WinningNumberExceptionTest {

    private val validator = InputValidator(Parser())

    @ParameterizedTest
    @MethodSource("provideWinningNumber")
    fun `당첨 번호가 잘못 입력 되었을 경우 예외가 발생한다`(input: String) {
        assertThrows<IllegalArgumentException> {
            validator.validateWinningNumbers(input)
        }
    }

    private companion object {
        @JvmStatic
        fun provideWinningNumber(): Stream<String> {
            return Stream.of(
                "",
                " ",
                "1,2,3,4",
                "1,2,3,4,5,6,7",
                "1,2,3,4,5,5",
                "1,2,3,a,4,5",
            )
        }
    }
}
