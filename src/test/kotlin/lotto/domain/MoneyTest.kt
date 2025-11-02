package lotto.domain

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class MoneyTest {

    @Test
    fun `금액이 1000원 단위가 아니면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            Money(1500)
        }

        assertThrows<IllegalArgumentException> {
            Money(999)
        }
    }

    @Test
    fun `금액이 1000원 단위면 정상 생성`() {
        assertDoesNotThrow {
            Money(2000)
        }
        assertDoesNotThrow {
            Money(10000)
        }
    }

    @Test
    fun `로또 구매 가능한 개수를 계산`() {
        val money = Money(100000)
        assertEquals(100, money.getLottoCount())
    }
}