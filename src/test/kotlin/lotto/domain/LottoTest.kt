package lotto.domain

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class LottoTest {

    @Test
    fun `로또 번호가 6개 아니면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1,2,3,4,5))
        }
    }

    @Test
    fun `로또 번호에 중복이 있으면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1,1,2,2,3,3))
        }
    }

    @Test
    fun `로또 번호가 1~45 벗어나면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(0,2,3,4,5,6))
        }

        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1,2,3,4,5,46))
        }
    }

    @Test
    fun `로또 번호 정렬 반환`() {
        val lotto = Lotto(listOf(6,5,4,3,2,1))
        assertEquals(listOf(1,2,3,4,5,6), lotto.getNumbers())
    }

    @Test
    fun `당첨 번호 일치 개수 반환`() {
        val lotto = Lotto(listOf(1,2,3,4,5,6))
        val winningNumbers = listOf(1,3,5,7,9,11)
        assertEquals(3, lotto.countMatch(winningNumbers))
    }

    @Test
    fun `보너스 번호 포함 여부 확인`() {
        val lotto = Lotto(listOf(1,2,3,4,5,6))
        assertTrue(lotto.contain(1))
        assertFalse(lotto.contain(10))
    }
}