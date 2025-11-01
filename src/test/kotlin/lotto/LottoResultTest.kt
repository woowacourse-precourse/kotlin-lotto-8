package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoResultTest {
    @Test
    fun `당첨 통계를 정확히 계산한다`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val lottos = listOf(
            Lotto(listOf(1, 2, 3, 4, 5, 6)), // 1등
            Lotto(listOf(1, 2, 3, 4, 5, 7)), // 2등
            Lotto(listOf(1, 2, 3, 4, 5, 8)), // 3등
            Lotto(listOf(1, 2, 3, 4, 8, 9)), // 4등
            Lotto(listOf(1, 2, 3, 8, 9, 10)), // 5등
            Lotto(listOf(8, 9, 10, 11, 12, 13)) // 꽝
        )

        val result = LottoResult(lottos, winningLotto)

        assertThat(result.getCountByRank(Rank.FIRST)).isEqualTo(1)
        assertThat(result.getCountByRank(Rank.SECOND)).isEqualTo(1)
        assertThat(result.getCountByRank(Rank.THIRD)).isEqualTo(1)
        assertThat(result.getCountByRank(Rank.FOURTH)).isEqualTo(1)
        assertThat(result.getCountByRank(Rank.FIFTH)).isEqualTo(1)
    }

    @Test
    fun `수익률을 정확히 계산한다`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val lottos = listOf(
            Lotto(listOf(1, 2, 3, 8, 9, 10)) // 5등 (5,000원)
        )

        val result = LottoResult(lottos, winningLotto)
        val profitRate = result.calculateProfitRate(8000)

        assertThat(profitRate).isEqualTo(62.5)
    }

    @Test
    fun `당첨되지 않으면 수익률은 0이다`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val lottos = listOf(
            Lotto(listOf(8, 9, 10, 11, 12, 13))
        )

        val result = LottoResult(lottos, winningLotto)
        val profitRate = result.calculateProfitRate(1000)

        assertThat(profitRate).isEqualTo(0.0)
    }
}
