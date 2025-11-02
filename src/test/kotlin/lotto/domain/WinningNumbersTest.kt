package lotto.domain

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class WinningNumbersTest {

    @Test
    fun `번호가 6개가 아니면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            WinningNumbers(listOf(1, 2, 3, 4, 5), 6)
        }
    }

    @Test
    fun `번호에 중복이 있으면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            WinningNumbers(listOf(1, 2, 3, 3, 4, 5), 6)
        }
    }

    @Test
    fun `번호가 1~45 범위를 벗어나면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            WinningNumbers(listOf(0, 2, 3, 4, 5, 6), 7)
        }
        assertThrows<IllegalArgumentException> {
            WinningNumbers(listOf(1, 2, 3, 4, 5, 46), 7)
        }
    }

    @Test
    fun `보너스 번호가 1~45 범위를 벗어나면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            WinningNumbers(listOf(1, 2, 3, 4, 5, 6), 0)
        }
        assertThrows<IllegalArgumentException> {
            WinningNumbers(listOf(1, 2, 3, 4, 5, 6), 46)
        }
    }

    @Test
    fun `보너스 번호가 기존 당첨 번호와 중복되면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            WinningNumbers(listOf(1, 2, 3, 4, 5, 6), 3)
        }
    }

    @Test
    fun `정상 입력 시 getNumbers와 getBouns가 올바른 값 반환`() {
        val winningNumbers = WinningNumbers(listOf(1, 2, 3, 4, 5, 6), 7)
        assertEquals(listOf(1, 2, 3, 4, 5, 6), winningNumbers.getNumbers())
        assertEquals(7, winningNumbers.getBouns())
    }

}