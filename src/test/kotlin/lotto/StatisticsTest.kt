package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class StatisticsTest {
    @Test
    @DisplayName("Lotto.countMatches: 일치하는 번호 개수 계산")
    fun `일치하는 번호 개수 계산`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        val winningNumbers = listOf(1, 2, 3, 7, 8, 9)
        assertThat(lotto.countMatches(winningNumbers)).isEqualTo(3)
    }

    @Test
    @DisplayName("Lotto.countMatches: 일치하는 번호가 없을 때 0 반환")
    fun `일치하는 번호 0개`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        val winningNumbers = listOf(11, 12, 13, 14, 15, 16)
        assertThat(lotto.countMatches(winningNumbers)).isEqualTo(0)
    }

    @Test
    @DisplayName("calculateStatistics: 전체 통계 집계 테스트")
    fun `전체 통계 집계`() {
        val lottos = listOf(
            Lotto(listOf(1, 2, 3, 4, 5, 6)), // 1등
            Lotto(listOf(1, 2, 3, 4, 5, 7)), // 2등
            Lotto(listOf(1, 2, 3, 4, 5, 8)), // 3등
            Lotto(listOf(1, 2, 3, 4, 8, 9)), // 4등
            Lotto(listOf(1, 2, 3, 8, 9, 10)), // 5등
            Lotto(listOf(1, 2, 8, 9, 10, 11)), // 꽝
            Lotto(listOf(1, 8, 9, 10, 11, 12))  // 꽝
        )
        val winningNumbers = listOf(1, 2, 3, 4, 5, 6)
        val bonusNumber = 7

        val statistics = calculateStatistics(lottos, winningNumbers, bonusNumber)

        assertThat(statistics[Rank.FIRST]).isEqualTo(1)
        assertThat(statistics[Rank.SECOND]).isEqualTo(1)
        assertThat(statistics[Rank.THIRD]).isEqualTo(1)
        assertThat(statistics[Rank.FOURTH]).isEqualTo(1)
        assertThat(statistics[Rank.FIFTH]).isEqualTo(1)
        assertThat(statistics[Rank.MISS]).isEqualTo(2)
    }

    @Test
    @DisplayName("calculateStatistics: 꽝(MISS)만 나오는 경우")
    fun `꽝만 나오는 통계 집계`() {
        val lottos = listOf(
            Lotto(listOf(10, 11, 12, 13, 14, 15)),
            Lotto(listOf(20, 21, 22, 23, 24, 25))
        )
        val winningNumbers = listOf(1, 2, 3, 4, 5, 6)
        val bonusNumber = 7

        val statistics = calculateStatistics(lottos, winningNumbers, bonusNumber)
        
        assertThat(statistics[Rank.FIRST]).isEqualTo(0)
        assertThat(statistics[Rank.FIFTH]).isEqualTo(0)
        assertThat(statistics[Rank.MISS]).isEqualTo(2)
    }


}