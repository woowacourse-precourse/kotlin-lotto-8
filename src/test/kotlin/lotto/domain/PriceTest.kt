package lotto.domain

import lotto.exception.ErrorMessage.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class PriceTest {

    @Test
    @DisplayName("로또 구입 금액이 2,000원 일때")
    fun `구입 금액 1,000원으로 나누어 떨어지면 정상적으로 숫자로 변환`() {
        // given
        val input = "2000"

        // when
        val price = Price.parse(input)
        //then
        assertEquals(2_000, price.value)

    }

    @Test
    @DisplayName("로또 구입 금액이 0원 일때")
    fun `구입 금액이 0원이면 로또를 구매 할수 없으므로 예외 처리`() {
        // given
        val input = "0"

        // when + then

        val ex = assertThrows<IllegalArgumentException> { Price.parse(input) }

        assertEquals(PRICE_MUST_BE_POSITIVE.message, ex.message)

    }

    @Test
    @DisplayName("로또 구입 금액이 1,350원 일때")
    fun `구입 금액이 1000원 단위로 나누어 떨어지지 않으면 예외 처리,`() {
        // given
        val input = "1350"

        // when + then
        val ex = assertThrows<IllegalArgumentException> { Price.parse(input) }

        assertEquals(PRICE_MUST_BE_MULTIPLE_OF_1000_WON.message, ex.message)

    }

    @Test
    @DisplayName("로또 구입 금액이 숫자가 아닌 문자 일때")
    fun `구입 금액이 숫자가 아닌 문자이면 예외 처리,`() {
        // given
        val input = "xx"

        // when + then
        val ex = assertThrows<IllegalArgumentException> { Price.parse(input) }

        assertEquals(INVALID_NUMBER_INPUT.message, ex.message)

    }


    @Test
    @DisplayName("로또 구입 금액이 빈 문자열 일때")
    fun `구입 금액이 반 문자열 이면 예외 처리,`() {
        // given
        val input = " "

        // when + then
        val ex = assertThrows<IllegalArgumentException> { Price.parse(input) }

        assertEquals(INVALID_NUMBER_INPUT.message, ex.message)

    }



}