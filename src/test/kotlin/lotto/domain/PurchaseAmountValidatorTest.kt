package lotto.domain

import lotto.domain.validator.PurchaseAmountValidator
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class PurchaseAmountValidatorTest {

    @Test
    fun `구입 금액이 1000원 단위가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            PurchaseAmountValidator.validate("1500")
        }
    }

    @Test
    fun `구입 금액이 1000원 미만이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            PurchaseAmountValidator.validate("500")
        }
    }

    @Test
    fun `구입 금액이 숫자가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            PurchaseAmountValidator.validate("abc")
        }
    }

    @Test
    fun `올바른 구입 금액은 예외가 발생하지 않는다`() {
        val amount = PurchaseAmountValidator.validate("2000")
        assertThat(amount).isEqualTo(2000)
    }
}
