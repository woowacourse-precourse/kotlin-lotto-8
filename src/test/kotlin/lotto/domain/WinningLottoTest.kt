package lotto.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class WinningLottoTest {
    @Test
    fun `로또 리스트를 받아서 각 등수별 당첨 개수를 정확히 계산한다`() {
        // given
        val winningLotto = WinningLotto(
            listOf(1, 2, 3, 4, 5, 6),
            7
        )

        val lottos = listOf(
            Lotto.from(listOf(1, 2, 3, 4, 5, 6)),    // 1등
            Lotto.from(listOf(1, 2, 3, 4, 5, 7)),    // 2등
            Lotto.from(listOf(1, 2, 3, 4, 5, 8)),    // 3등
            Lotto.from(listOf(1, 2, 3, 4, 10, 11)),  // 4등
            Lotto.from(listOf(1, 2, 3, 12, 13, 14)),  // 5등
            Lotto.from(listOf(1, 2, 3, 15, 16, 17)),  // 5등
            Lotto.from(listOf(10, 11, 12, 13, 14, 15)) // 꽝
        )

        val expectedRankCount = mapOf(
            LottoRank.FIRST to 1,
            LottoRank.SECOND to 1,
            LottoRank.THIRD to 1,
            LottoRank.FOURTH to 1,
            LottoRank.FIFTH to 2
        )

        // when
        val rankCount = winningLotto.match(lottos)

        // then
        assertThat(rankCount).isEqualTo(expectedRankCount)
    }
}