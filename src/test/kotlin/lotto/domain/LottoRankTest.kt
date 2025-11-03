package lotto.domain

import lotto.domain.model.LottoRank
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoRankTest {

    @Test
    fun `일치하는 번호 개수와 보너스 번호 일치 여부에 따라 올바른 등수를 반환한다`() {
        assertThat(LottoRank.valueOf(6, false)).isEqualTo(LottoRank.FIRST)
        assertThat(LottoRank.valueOf(5, true)).isEqualTo(LottoRank.SECOND)
        assertThat(LottoRank.valueOf(5, false)).isEqualTo(LottoRank.THIRD)
        assertThat(LottoRank.valueOf(4, false)).isEqualTo(LottoRank.FOURTH)
        assertThat(LottoRank.valueOf(3, false)).isEqualTo(LottoRank.FIFTH)
        assertThat(LottoRank.valueOf(2, false)).isEqualTo(LottoRank.MISS)
    }
}
