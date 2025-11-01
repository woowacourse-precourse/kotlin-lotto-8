package lotto.util

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class ParserUtilTest {

    @Test
    fun `parseLottoNumbers 정상 입력`() {
        val input = "1,2,3,4,5,6"
        val result = ParserUtil.parseLottoNumbers(input)
        assertEquals(listOf(1,2,3,4,5,6), result)
    }

    @Test
    fun `parseLottoNumbers 공백 포함 입력`() {
        val input = "1, 2 , 3 ,4 ,5,6"
        val result = ParserUtil.parseLottoNumbers(input)
        assertEquals(listOf(1,2,3,4,5,6), result)
    }

    @Test
    fun `parseLottoNumbers 잘못된 입력`() {
        val input = "1,2,abc"
        assertThrows<IllegalArgumentException> {
            ParserUtil.parseLottoNumbers(input)
        }
    }

    @Test
    fun `parseToInt 정상 입력`() {
        assertEquals(123, ParserUtil.parseToInt("123"))
    }

    @Test
    fun `parseToInt 잘못된 입력`() {
        assertThrows<IllegalArgumentException> {
            ParserUtil.parseToInt("abc")
        }
    }
}