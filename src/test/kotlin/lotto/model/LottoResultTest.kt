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
        val purchaseAmount = 5_000L
        val lottos = emptyList<Lotto>()

        // when
        val result = LottoResult(lottos, rankCount, purchaseAmount)

        // then
        assertThat(result.totalPrize).isEqualTo(2_000_100_000L)
        assertThat("%.1f".format(result.profitRate)).isEqualTo("40002000.0")
    }
}