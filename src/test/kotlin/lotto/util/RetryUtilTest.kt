package lotto.util

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class RetryUtilTest {

    @Test
    fun `정상 블록이면 바로 반환`() {
        val result = RetryUtil.retrySuccess { 42 }
        assertEquals(42, result)
    }

    @Test
    fun `예외 발생 후 정상 반환`() {
        var attempt = 0
        val result = RetryUtil.retrySuccess {
            attempt++
            if (attempt < 3) {
                throw IllegalArgumentException("시도 실패")
            }
            99
        }
        assertEquals(99, result)
        assertEquals(3, attempt)
    }
}