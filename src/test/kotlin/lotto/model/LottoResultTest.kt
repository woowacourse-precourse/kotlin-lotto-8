package lotto.model

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals

class LottoResultTest {
    @Test
    fun `당첨 금액을 계산한다`() {
        val ranks = listOf(Rank.FIFTH, Rank.FOURTH, Rank.NONE)
        val result = LottoResult(ranks)
        assertEquals(55_000, result.calculateProfit())
    }

    @Test
    fun `수익률을 계산한다`() {
        val ranks = listOf(Rank.FIFTH)
        val result = LottoResult(ranks)
        assertEquals(62.5, result.calculateProfitRate(8000), 0.1)
    }

    @Test
    fun `특정 등수의 당첨 개수를 반환한다`() {
        val ranks = listOf(Rank.FIFTH, Rank.FIFTH, Rank.FOURTH, Rank.NONE)
        val result = LottoResult(ranks)
        assertEquals(2, result.getWinningCount(Rank.FIFTH))
        assertEquals(1, result.getWinningCount(Rank.FOURTH))
        assertEquals(0, result.getWinningCount(Rank.THIRD))
    }
}

