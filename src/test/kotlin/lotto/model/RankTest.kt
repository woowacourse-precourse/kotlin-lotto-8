package lotto.model

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals

class RankTest {
    @Test
    fun `6개 일치하면 1등이다`() {
        assertEquals(Rank.FIRST, Rank.getRankFromMatch(6, false))
    }

    @Test
    fun `5개 일치하고 보너스 볼이 일치하면 2등이다`() {
        assertEquals(Rank.SECOND, Rank.getRankFromMatch(5, true))
    }

    @Test
    fun `5개 일치하고 보너스 볼이 불일치하면 3등이다`() {
        assertEquals(Rank.THIRD, Rank.getRankFromMatch(5, false))
    }

    @Test
    fun `4개 일치하면 4등이다`() {
        assertEquals(Rank.FOURTH, Rank.getRankFromMatch(4, false))
    }

    @Test
    fun `3개 일치하면 5등이다`() {
        assertEquals(Rank.FIFTH, Rank.getRankFromMatch(3, false))
    }

    @Test
    fun `2개 이하 일치하면 낙첨이다`() {
        assertEquals(Rank.NONE, Rank.getRankFromMatch(2, false))
        assertEquals(Rank.NONE, Rank.getRankFromMatch(1, false))
        assertEquals(Rank.NONE, Rank.getRankFromMatch(0, false))
    }
}

