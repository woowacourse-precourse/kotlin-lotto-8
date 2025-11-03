package lotto.domain.result

import lotto.domain.numbers.WinnerNumbers
import lotto.exception.ErrorMessage
import lotto.exception.ErrorMessage.INVALID_NUMBER_INPUT
import lotto.exception.ErrorMessage.LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.assertThrows
import kotlin.test.Test

class WinnerNumbersTest {

    @DisplayName("당첨 번호는 로또 번호 범위에 속해야한다")
    @Test
    fun `당첨 번호는 로또 번호 번호 1과 45 사이에 있지 않으면 예외 처리한다`() {

        val error =
            assertThrows<IllegalArgumentException> { WinnerNumbers.parseNumbers("-1,1,2,3,4,0") }

        // then
        val ex = assertEquals(LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45.message, error.message)
    }

    @DisplayName("당첨 번호는 6개 여야 한다")
    @Test
    fun `당첨 번호는 6개 여야 한다`() {

        val error =
            assertThrows<IllegalArgumentException> { WinnerNumbers.parseNumbers("1,2,3,4,5,6,7") }

        // then
        val ex = assertEquals(ErrorMessage.LOTTO_NUMBERS_MUST_BE_6.message, error.message)
    }


    @DisplayName("당첨 번호는 숫자만 입력해야 한다.")
    @Test
    fun `당첨 번호는 숫자가 아니면 예외 차리`() {

        val error =
            assertThrows<IllegalArgumentException> { WinnerNumbers.parseNumbers("1,2,3,4,5,h") }

        // then
        val ex = assertEquals(INVALID_NUMBER_INPUT.message, error.message)
    }
}

