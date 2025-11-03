package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class PurchaseAmountTest {
    @Test
    @DisplayName("정상적인 구입금액 입력 - Positive Test Case")
    fun `정상적인 금액 입력 시 금액 반환`() {
        assertThat(validatePurchaseAmount("8000")).isEqualTo(8000)
    }

    @Test
    @DisplayName("구입금액이 null이거나 빈 값일 때 예외 발생")
    fun `빈 값 입력 시 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            validatePurchaseAmount(null)
        }
        assertThrows<IllegalArgumentException> {
            validatePurchaseAmount("")
        }
    }

    @Test
    @DisplayName("구입금액이 숫자가 아닐 때 예외 발생")
    fun `숫자가 아닌 값 입력 시 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            validatePurchaseAmount("1000j")
        }
        assertThrows<IllegalArgumentException> {
            validatePurchaseAmount("abc")
        }
    }

    @Test
    @DisplayName("구입금액이 0원 이하일 때 예외 발생")
    fun `0원 이하 입력 시 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            validatePurchaseAmount("0")
        }
        assertThrows<IllegalArgumentException> {
            validatePurchaseAmount("-1000")
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["1001", "2500", "999", "1000.5"])
    @DisplayName("구입금액이 1,000원 단위가 아닐 때 예외 발생")
    fun `1000원 단위가 아닐 시 예외 발생`(input: String) {
        assertThrows<IllegalArgumentException> {
            validatePurchaseAmount(input)
        }
    }

}