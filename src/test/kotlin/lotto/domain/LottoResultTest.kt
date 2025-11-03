package lotto.domain

import lotto.domain.model.LottoRank
import lotto.domain.model.LottoResult
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoResultTest {

    @Test
    fun `총 당첨금을 정확하게 계산한다`() {
        val rankCounts = mapOf(
            LottoRank.FIFTH to 1,
            LottoRank.FOURTH to 1
        )
        val lottoResult = LottoResult(rankCounts)
        val totalWinningMoney = lottoResult.getTotalWinningMoney()
        assertThat(totalWinningMoney).isEqualTo(55000)
    }

    @Test
    fun `수익률을 정확하게 계산한다`() {
        val rankCounts = mapOf(LottoRank.FIFTH to 1)
        val lottoResult = LottoResult(rankCounts)
        val profitRate = lottoResult.calculateProfitRate(8000)
        assertThat(profitRate).isEqualTo(62.5)
    }
}
