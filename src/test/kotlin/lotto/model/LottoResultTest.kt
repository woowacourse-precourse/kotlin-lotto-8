package lotto.model

import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThat

class LottoResultTest {
    @Test
    fun `총 당첨금과 수익률이 올바르게 계산된다`() {
        // given
        val rankCount = mapOf(
            LottoRank.FIRST to 1,
            LottoRank.FOURTH to 2
        )
        val purchaseAmount = TEST_PURCHASE_AMOUNT
        val lottos = emptyList<Lotto>()

        // when
        val result = LottoResult(lottos, rankCount, purchaseAmount)

        // then
        assertThat(result.totalPrize).isEqualTo(TEST_EXPECTED_PRIZE)
        assertThat(TEST_PROFIT_RATE_FORMAT.format(result.profitRate)).isEqualTo(TEST_EXPECTED_PROFIT_RATE)
    }

    companion object {
        private const val TEST_PURCHASE_AMOUNT = 5_000L
        private const val TEST_EXPECTED_PRIZE = 2_000_100_000L
        private const val TEST_EXPECTED_PROFIT_RATE = "40002000.0"
        private const val TEST_PROFIT_RATE_FORMAT = "%.1f"
    }
}