package lotto

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BonusNumberTest {
    private val winningLotto = Lotto(listOf(1, 2, 3, 4, 5, 6))

    @Test
    fun `보너스 번호가 null이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate(null, winningLotto)
        }
    }

    @Test
    fun `보너스 번호가 빈 문자열이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("", winningLotto)
        }
    }

    @Test
    fun `보너스 번호가 공백 문자열이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("    ", winningLotto)
        }
    }

    @Test
    fun `보너스 번호가 숫자가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("sad1234", winningLotto)
        }
    }

    @Test
    fun `보너스 번호가 1 미만이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("0", winningLotto)
        }
    }

    @Test
    fun `보너스 번호가 45 초과면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("46", winningLotto)
        }
    }

    @Test
    fun `보너스 번호가 당첨 번호와 중복되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("6", winningLotto)
        }
    }

    @Test
    fun `정상적인 보너스 번호는 숫자를 반환한다`() {
        val bonusNumber = BonusNumberValidator.validate("7", winningLotto)
        assertThat(bonusNumber).isEqualTo(7)
    }
}