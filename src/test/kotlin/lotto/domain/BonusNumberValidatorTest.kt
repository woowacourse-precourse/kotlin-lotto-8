package lotto.domain

import lotto.domain.validator.BonusNumberValidator
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BonusNumberValidatorTest {

    @Test
    fun `보너스 번호가 숫자가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("a", listOf(1, 2, 3, 4, 5, 6))
        }
    }

    @Test
    fun `보너스 번호가 1부터 45 사이의 숫자가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("46", listOf(1, 2, 3, 4, 5, 6))
        }
    }

    @Test
    fun `보너스 번호가 당첨 번호와 중복되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            BonusNumberValidator.validate("6", listOf(1, 2, 3, 4, 5, 6))
        }
    }

    @Test
    fun `올바른 보너스 번호는 예외가 발생하지 않는다`() {
        val bonusNumber = BonusNumberValidator.validate("7", listOf(1, 2, 3, 4, 5, 6))
        assertThat(bonusNumber).isEqualTo(7)
    }
}
