package lotto

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

class LottoResultCalculatorTest {
    private val winningLotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
    private val bonusNumber = 7

    // 1. 로또 1장 테스트
    @Test
    fun `1등 테스트`() {
        val myLotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        val rank = LottoResultCalculator.calculateRank(myLotto, winningLotto, bonusNumber)
        assertThat(rank).isEqualTo(Rank.FIRST)
    }

    @Test
    fun `2등 테스트`() {
        val myLotto = Lotto(listOf(7, 2, 3, 4, 5, 6))
        val rank = LottoResultCalculator.calculateRank(myLotto, winningLotto, bonusNumber)
        assertThat(rank).isEqualTo(Rank.SECOND)
    }

    @Test
    fun `3등 테스트`() {
        val myLotto = Lotto(listOf(45, 2, 3, 4, 5, 6))
        val rank = LottoResultCalculator.calculateRank(myLotto, winningLotto, bonusNumber)
        assertThat(rank).isEqualTo(Rank.THIRD)
    }

    @Test
    fun `4등 테스트`() {
        val myLotto = Lotto(listOf(44, 45, 3, 4, 5, 6))
        val rank = LottoResultCalculator.calculateRank(myLotto, winningLotto, bonusNumber)
        assertThat(rank).isEqualTo(Rank.FOURTH)
    }

    @Test
    fun `5등 테스트`() {
        val myLotto = Lotto(listOf(43, 44, 45, 4, 5, 6))
        val rank = LottoResultCalculator.calculateRank(myLotto, winningLotto, bonusNumber)
        assertThat(rank).isEqualTo(Rank.FIFTH)
    }

    @Test
    fun `꽝 테스트`() {
        val myLotto = Lotto(listOf(40, 41, 42, 43, 44, 45))
        val rank = LottoResultCalculator.calculateRank(myLotto, winningLotto, bonusNumber)
        assertThat(rank).isEqualTo(Rank.MISS)
    }

    // 2. "통계 집계" 테스트
    @Test
    fun `여러 장의 로또가 통계에 정확히 집계되는지 테스트`() {
        val myLottos = listOf(
            Lotto(listOf(1, 2, 3, 10, 11, 12)), // 5등
            Lotto(listOf(1, 2, 3, 13, 14, 15)), // 5등
            Lotto(listOf(1, 2, 16, 17, 18, 19))  // 꽝
        )
        val stats = LottoResultCalculator.calculateStatistics(myLottos, winningLotto, bonusNumber)

        assertThat(stats[Rank.FIFTH]).isEqualTo(2)
        assertThat(stats[Rank.MISS]).isEqualTo(1)
        assertThat(stats[Rank.FOURTH]).isEqualTo(0)
    }

    // 3. "수익률 계산" 테스트
    @Test
    fun `수익률이 정확히 계산되는지 테스트`() {
        val stats = mapOf(Rank.FIFTH to 1, Rank.MISS to 7)
        val profitRate = LottoResultCalculator.calculateProfitRate(stats, 8000)

        assertThat(profitRate).isEqualTo(62.5)
    }
}