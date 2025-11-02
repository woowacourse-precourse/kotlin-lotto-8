package lotto

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class WinningNumberTest {
    @Test
    fun `당첨 번호가 null이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate(null)
        }
    }

    @Test
    fun `당첨 번호가 빈 문자열이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("")
        }
    }

    @Test
    fun `당첨 번호가 공백 문자열이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("    ")
        }
    }
    @Test
    fun `당첨 번호에 숫자가 아닌 문자가 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("1,2,3,4,5,abc")
        }
    }

    @Test
    fun `당첨 번호에 빈 값이 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("1,2,3,,5,6")
        }
    }

    @Test
    fun `당첨 번호에 중복이 있으면 예외가 발생한다`() {
        // 이 예외는 Lotto.kt의 init이 던질 것입니다.
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("1,2,3,4,5,5")
        }
    }

    @Test
    fun `당첨 번호가 6개가 아니면 예외가 발생한다`() {
        // 이 예외는 Lotto.kt의 init이 던질 것입니다.
        assertThrows<IllegalArgumentException> {
            WinningNumberValidator.validate("1,2,3,4,5")
        }
    }

    @Test
    fun `정상적인 당첨 번호는 Lotto 객체를 반환한다`() {
        val winningLotto = WinningNumberValidator.validate("1,2,3,4,5,6")
        assertThat(winningLotto).isNotNull
    }
}