package lotto.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoRankTest {

    @Test
    fun `로또 번호 6개 일치 1등 테스트`() {
        val rank = LottoRank.of(6, false)
        assertThat(LottoRank.FIRST).isEqualTo(rank)
    }

    @Test
    fun `로또 번호 5개 일치 보너스 번호 일치 2등 테스트`() {
        val rank = LottoRank.of(5, true)
        assertThat(LottoRank.SECOND).isEqualTo(rank)
    }

    @Test
    fun `로또 번호 5개 일치 3등 테스트`() {
        val rank = LottoRank.of(5, false)
        assertThat(LottoRank.THIRD).isEqualTo(rank)
    }

    @Test
    fun `로또 번호 4개 일치 4등 테스트`() {
        val rank = LottoRank.of(4, false)
        assertThat(LottoRank.FOURTH).isEqualTo(rank)
    }

    @Test
    fun `로또 번호 3개 일치 5등 테스트`() {
        val rank = LottoRank.of(3, false)
        assertThat(LottoRank.FIFTH).isEqualTo(rank)
    }

    @Test
    fun `로또 번호 2개 이하 일치 꽝 테스트`() {
        val rank = LottoRank.of(2, false)
        assertThat(LottoRank.DEFAULT).isEqualTo(rank)
    }
}