package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class WinningLottoTest {
    @Test
    fun `당첨 번호와 6개 일치하면 1등이다`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))

        val rank = winningLotto.match(lotto)

        assertThat(rank).isEqualTo(Rank.FIRST)
    }

    @Test
    fun `당첨 번호와 5개 일치하고 보너스 번호가 일치하면 2등이다`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 7))

        val rank = winningLotto.match(lotto)

        assertThat(rank).isEqualTo(Rank.SECOND)
    }

    @Test
    fun `당첨 번호와 5개 일치하고 보너스 번호가 일치하지 않으면 3등이다`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 8))

        val rank = winningLotto.match(lotto)

        assertThat(rank).isEqualTo(Rank.THIRD)
    }

    @Test
    fun `보너스 번호가 1부터 45 범위를 벗어나면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 46)
        }
    }

    @Test
    fun `보너스 번호가 당첨 번호와 중복되면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 6)
        }
    }
}
