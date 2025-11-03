package lotto.validator

import lotto.util.Parser
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream

class PurchaseAmountExceptionTest {

    private val validator = InputValidator(Parser())

    @ParameterizedTest
    @MethodSource("provideValidPurchaseAmount")
    fun `잘못된 구입금액이 입력될 경우 예외가 발생한다`(input: String) {
        assertThrows<IllegalArgumentException> {
            validator.validatePurchaseAmount(input)
        }
    }

    private companion object {
        @JvmStatic
        fun provideValidPurchaseAmount(): Stream<String> {
            return Stream.of(
                "",
                " ",
                "0",
                "-8000",
                "8000 ",
                "8a00",
                "7500",
                "8000.0",
                "9999999999999999",
            )
        }
    }
}
