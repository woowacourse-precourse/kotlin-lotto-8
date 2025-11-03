package lotto.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoResultTest {

    @Test
    fun `당첨금 계산 테스트`() {
        val res = LottoResult(
            mapOf(
                LottoRank.FOURTH to 1,
                LottoRank.FIFTH to 1
            ), 5
        )

        assertThat(res.totalPrize()).isEqualTo(55_000L)
    }

    @Test
    fun `당첨금 큰수 계산 테스트`() {
        val res = LottoResult(
            mapOf(
                LottoRank.FIRST to 4
            ), 5
        )

        assertThat(res.totalPrize()).isEqualTo(8_000_000_000)
    }

    @Test
    fun `당첨 개수 계산 테스트`() {
        val res = LottoResult(
            mapOf(
                LottoRank.FIRST to 4
            ), 5
        )

        assertThat(res.getCount(LottoRank.FIRST)).isEqualTo(4)
    }

    @Test
    fun `당첨 수익률 계산 테스트`() {
        val res = LottoResult(
            mapOf(
                // 5_000 * 2
                LottoRank.FIFTH to 2
            ), 10
        )

        assertThat(res.rateReturn()).isEqualTo(100.0)
    }
}