package lotto

import org.assertj.core.api.Assertions.*
import org.junit.jupiter.api.Test

class RankTest {
    @Test
    fun `6개 일치하면 1등`() {
        assertThat(Rank.of(6, true)).isEqualTo(Rank.FIRST)
        assertThat(Rank.of(6, false)).isEqualTo(Rank.FIRST)
    }

    @Test
    fun `5개 일치하고 보너스 일치면 2등`() {
        assertThat(Rank.of(5, true)).isEqualTo(Rank.SECOND)
    }

    @Test
    fun `5개 일치하고 보너스 불일치면 3등`() {
        assertThat(Rank.of(5, false)).isEqualTo(Rank.THIRD)
    }

    @Test
    fun `4개 일치하면 4등`() {
        assertThat(Rank.of(4, false)).isEqualTo(Rank.FOURTH)
    }

    @Test
    fun `3개 일치하면 5등`() {
        assertThat(Rank.of(3, false)).isEqualTo(Rank.FIFTH)
    }

    @Test
    fun `2개 이하 일치하면 꽝`() {
        assertThat(Rank.of(2, false)).isEqualTo(Rank.MISS)
        assertThat(Rank.of(1, false)).isEqualTo(Rank.MISS)
        assertThat(Rank.of(0, false)).isEqualTo(Rank.MISS)
    }
}