package lotto.domain

import lotto.util.TestConstants
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class WinningLottoTest {
    @Test
    fun `로또 리스트를 받아서 각 등수별 당첨 개수를 정확히 계산한다`() {

        // given
        val winningLotto = WinningLotto(
            TestConstants.TEST_WINNING_NUMBERS,
            TestConstants.TEST_BONUS_NUMBER
        )
        val lottos = listOf(
            Lotto.from(TEST_FIRST_RANK),
            Lotto.from(TEST_SECOND_RANK),
            Lotto.from(TEST_THIRD_RANK),
            Lotto.from(TEST_FOURTH_RANK),
            Lotto.from(TEST_FIFTH_RANK),
            Lotto.from(NONE)
        )
        val expectedRankCount = mapOf(
            LottoRank.FIRST to 1,
            LottoRank.SECOND to 1,
            LottoRank.THIRD to 1,
            LottoRank.FOURTH to 1,
            LottoRank.FIFTH to 1
        )

        // when
        val rankCount = winningLotto.match(lottos)

        // then
        assertThat(rankCount).isEqualTo(expectedRankCount)
    }

    private companion object {
        private val TEST_FIRST_RANK = listOf(1, 2, 3, 4, 5, 6)
        private val TEST_SECOND_RANK = listOf(1, 2, 3, 4, 5, 7)
        private val TEST_THIRD_RANK = listOf(1, 2, 3, 4, 5, 8)
        private val TEST_FOURTH_RANK = listOf(1, 2, 3, 4, 10, 11)
        private val TEST_FIFTH_RANK = listOf(1, 2, 3, 12, 13, 14)
        private val NONE = listOf(10, 11, 12, 13, 14, 15)
    }
}