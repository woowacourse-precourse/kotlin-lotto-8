package lotto

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.assertj.core.api.Assertions.*

class MoneyTest {
    @Test
    fun `구입 금액이 숫자가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            MoneyValidator.validate("sad1234")
        }
    }

    @Test
    fun `구입 금액이 1000원 단위가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            MoneyValidator.validate("1500")
        }
    }

    @Test
    fun `구입 금액이 0 이하이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            MoneyValidator.validate("0")
        }
    }

    @Test
    fun `정상적인 구입 금액은 금액을 반환한다`() {
        val money = MoneyValidator.validate("3000")
        assertThat(money).isEqualTo(3000)
    }
}