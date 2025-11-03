package lotto.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class LottoStatisticsTest {
    @Test
    @DisplayName("통계 수치를 제대로 계산한다")
    fun `통계 계산`() {
        val matcher = LottoMatcher(intArrayOf(1, 2, 3, 4, 5, 6), 7)
        val lottos = listOf(
            Lotto(intArrayOf(1, 2, 3, 10, 11, 12)),
            Lotto(intArrayOf(10, 11, 12, 13, 14, 15)),
            Lotto(intArrayOf(1, 2, 13, 14, 15, 16))
        )
        val statistics = LottoStatistics.calculatePrize(lottos, matcher)

        assertThat(statistics[LottoResult.FOURTH]).isEqualTo(0)
        assertThat(statistics[LottoResult.FIFTH]).isEqualTo(1)
        assertThat(statistics[LottoResult.MISS]).isEqualTo(2)
    }

    @Test
    @DisplayName("총 당첨금을 제대로 계산한다")
    fun `총 당첨금`() {
        val statistics = mapOf(
            LottoResult.FIFTH to 1,
            LottoResult.FOURTH to 2,
            LottoResult.MISS to 5
        )
        val totalPrize = LottoStatistics.calculateTotalPrize(statistics)

        assertThat(totalPrize).isEqualTo(5_000 + 50_000 * 2)
    }

    @Test
    @DisplayName("수익률을 제대로 계산한다")
    fun `수익률 계산`() {
        val totalPrize = 5_000L
        val purchaseAmount = 8_000
        val rate = LottoStatistics.calculateReturnRate(totalPrize, purchaseAmount)

        assertThat(rate).isEqualTo(62.5)
    }

    @Test
    @DisplayName("수익률을 계산할 때 반올림을 제대로 반영한다")
    fun `수익률 반올림 계산`() {
        val totalPrize = 5_000L
        val purchaseAmount = 3_000
        val rate = LottoStatistics.calculateReturnRate(totalPrize, purchaseAmount)

        assertThat(rate).isEqualTo(166.7)
    }
}
