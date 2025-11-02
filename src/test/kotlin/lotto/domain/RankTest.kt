package lotto.domain

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class RankTest {
    @Test
    fun `6개 일치할 경우 FIRST`() {
        assertEquals(Rank.FIRST, Rank.of(6, false))
    }

    @Test
    fun `5개 + 보너스 일치할 경우 SECOND`() {
        assertEquals(Rank.SECOND, Rank.of(5, true))
    }

    @Test
    fun `5개 맞고 보너스 일치할 경우 THIRD`() {
        assertEquals(Rank.THIRD, Rank.of(5, false))
    }

    @Test
    fun `4개 일치할 경우 FOURTH`() {
        assertEquals(Rank.FOURTH, Rank.of(4, false))
    }

    @Test
    fun `3개 일치할 경우 FIFTH`() {
        assertEquals(Rank.FIFTH, Rank.of(3, false))
    }

    @Test
    fun `2개 이하 일치할 경우 MISS`() {
        assertEquals(Rank.MISS, Rank.of(1, false))
    }
}