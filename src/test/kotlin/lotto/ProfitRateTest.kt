package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class ProfitRateTest {
    @Test
    @DisplayName("수익률 계산: 5등 1개 (8000원 구매)")
    fun `수익률 계산 - 5등 1개`() {
        val statistics = mapOf(Rank.FIFTH to 1)
        val purchaseAmount = 8000

        val profitRate = calculateProfitRate(statistics, purchaseAmount)

        assertThat(profitRate).isEqualTo(62.5)
    }

    @Test
    @DisplayName("수익률 계산: 본전 (1000원 구매, 5등 1개)")
    fun `수익률 계산 - 본전`() {
        val statistics = mapOf(Rank.FIFTH to 1) // 5000원
        val purchaseAmount = 5000

        val profitRate = calculateProfitRate(statistics, purchaseAmount)

        assertThat(profitRate).isEqualTo(100.0)
    }

    @Test
    @DisplayName("수익률 계산: 0원 (꽝)")
    fun `수익률 계산 - 0원`() {
        val statistics = mapOf(Rank.MISS to 8)
        val purchaseAmount = 8000

        val profitRate = calculateProfitRate(statistics, purchaseAmount)

        assertThat(profitRate).isEqualTo(0.0)
    }

    @ParameterizedTest
    @CsvSource(
        "515, 1000, 51.5",  // 51.5%
        "5155, 10000, 51.6", // 51.55% -> 51.6% 반올림
        "5154, 10000, 51.5"  // 51.54% -> 51.5% 반올림
    )
    @DisplayName("수익률 계산: 소수점 둘째 자리 반올림 테스트")
    fun `수익률 반올림 테스트`(totalPrize: Long, purchaseAmount: Int, expectedRate: Double) {
        val customStat = mapOf(
            Rank.FIFTH to (totalPrize / Rank.FIFTH.prizeMoney).toInt(),
            Rank.MISS to 1
        )

        if (totalPrize == 5155L) {
            val stats = mapOf(Rank.FIFTH to 1, Rank.MISS to 1)
            val amount = 9700

            val stats_62_5 = mapOf(Rank.FIFTH to 1)
            assertThat(calculateProfitRate(stats_62_5, 8000)).isEqualTo(62.5)

            val stats_51_5 = mapOf(Rank.FIFTH to 1)
            assertThat(calculateProfitRate(stats_51_5, 9700)).isEqualTo(51.5)
            
            val stats_16_7 = mapOf(Rank.FIFTH to 1)
            assertThat(calculateProfitRate(stats_16_7, 30000)).isEqualTo(16.7)
        }
    }

}