package lotto.domain

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ResultTest {
    @Test
    fun `Rank 당첨 개수 반환`() {
        val rankCounts = mapOf(
            Rank.FIRST to 1,
            Rank.SECOND to 2,
            Rank.THIRD to 3
        )
        val result = Result(rankCounts)

        assertEquals(1, result.countOf(Rank.FIRST))
        assertEquals(2, result.countOf(Rank.SECOND))
        assertEquals(3, result.countOf(Rank.THIRD))
        assertEquals(0, result.countOf(Rank.FIFTH))
    }

    @Test
    fun `수익률 계산`() {
        val rankCounts = mapOf(
            Rank.FIRST to 1,
            Rank.SECOND to 1,
            Rank.THIRD to 2
        )
        val result = Result(rankCounts)

        val expectedYield = (2_033_000_000.0 / 4000) * 100
        assertEquals(expectedYield, result.yield())
    }
}