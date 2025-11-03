package lotto.domain

import lotto.domain.validator.WinningNumberValidator
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class WinningNumberValidatorTest {

    @Test
    fun `당첨 번호의 개수가 6개가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("1,2,3,4,5")
        }
    }

    @Test
    fun `당첨 번호에 중복된 숫자가 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("1,2,3,4,5,5")
        }
    }

    @Test
    fun `당첨 번호가 1부터 45 사이의 숫자가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("1,2,3,4,5,46")
        }
    }

    @Test
    fun `당첨 번호에 숫자가 아닌 값이 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("1,2,3,4,5,a")
        }
    }

    @Test
    fun `올바른 당첨 번호는 예외가 발생하지 않는다`() {
        val numbers = WinningNumberValidator.validate("1,2,3,4,5,6")
        assertThat(numbers).isEqualTo(listOf(1, 2, 3, 4, 5, 6))
    }
}
