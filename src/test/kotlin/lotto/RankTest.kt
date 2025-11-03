package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class RankTest {
    @ParameterizedTest
    @CsvSource(
        "6, false, FIRST",
        "5, true, SECOND",
        "5, false, THIRD",
        "4, false, FOURTH",
        "3, false, FIFTH",
        "2, false, MISS",
        "1, true, MISS",
        "0, false, MISS"
    )
    @DisplayName("일치 개수와 보너스 여부로 정확한 등수를 반환해야 한다")
    fun `Rank valueOf 테스트`(matchCount: Int, bonusMatch: Boolean, expectedRank: Rank) {
        val rank = Rank.valueOf(matchCount, bonusMatch)
        assertThat(rank).isEqualTo(expectedRank)
    }

    @Test
    @DisplayName("2등과 3등을 정확히 구분해야 한다 (5개 일치)")
    fun `2등과 3등 구분 테스트`() {
        val rankSecond = Rank.valueOf(5, true)
        val rankThird = Rank.valueOf(5, false)

        assertThat(rankSecond).isEqualTo(Rank.SECOND)
        assertThat(rankThird).isEqualTo(Rank.THIRD)
    }

    @Test
    @DisplayName("상금이 정확히 할당되어야 한다")
    fun `상금 확인 테스트`() {
        assertThat(Rank.FIRST.prizeMoney).isEqualTo(2_000_000_000L)
        assertThat(Rank.SECOND.prizeMoney).isEqualTo(30_000_000L)
        assertThat(Rank.THIRD.prizeMoney).isEqualTo(1_500_000L)
        assertThat(Rank.FOURTH.prizeMoney).isEqualTo(50_000L)
        assertThat(Rank.FIFTH.prizeMoney).isEqualTo(5_000L)
        assertThat(Rank.MISS.prizeMoney).isEqualTo(0L)
    }

}