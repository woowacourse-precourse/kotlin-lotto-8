package lotto.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class LottoMatcherTest {
    private val matcher = LottoMatcher(intArrayOf(1, 2, 3, 4, 5, 6), 7)

    @Test
    @DisplayName("보너스 번호는 당첨 번호와 중복되어서 안된다")
    fun `보너스 중복 예외`() {
        assertThrows<IllegalStateException> {
            LottoMatcher(intArrayOf(1, 2, 3, 4, 5, 6), 6)
        }
    }

    @Test
    @DisplayName("6개의 숫자가 일치하면 1등이다")
    fun `1등`() {
        val lotto = Lotto(intArrayOf(1, 2, 3, 4, 5, 6))

        assertThat(matcher.determinePlace(lotto)).isEqualTo(LottoResult.FIRST)
    }

    @Test
    @DisplayName("5개의 숫자가 일치하고 보너스가 일치하면 2등이다)")
    fun `2등`() {
        val lotto = Lotto(intArrayOf(1, 2, 3, 4, 5, 7))

        assertThat(matcher.determinePlace(lotto)).isEqualTo(LottoResult.SECOND)
    }

    @Test
    @DisplayName("5개의 숫자가 일치하고 보너스가 일치하지 않으면 3등이다")
    fun `3등`() {
        val lotto = Lotto(intArrayOf(1, 2, 3, 4, 5, 8))

        assertThat(matcher.determinePlace(lotto)).isEqualTo(LottoResult.THIRD)
    }

    @Test
    @DisplayName("4개의 숫자가 일치하면 4등이다")
    fun `4등`() {
        val lotto = Lotto(intArrayOf(1, 2, 3, 4, 11, 12))

        assertThat(matcher.determinePlace(lotto)).isEqualTo(LottoResult.FOURTH)
    }


    @Test
    @DisplayName("3개의 숫자가 일치하면 5등이다")
    fun `5등`() {
        val lotto = Lotto(intArrayOf(1, 2, 3, 10, 11, 12))

        assertThat(matcher.determinePlace(lotto)).isEqualTo(LottoResult.FIFTH)
    }

    @Test
    @DisplayName("2개 이하로 일치하면 낙첨이다")
    fun `낙첨`() {
        val lotto = Lotto(intArrayOf(1, 2, 10, 11, 12, 13))

        assertThat(matcher.determinePlace(lotto)).isEqualTo(LottoResult.MISS)
    }
}
