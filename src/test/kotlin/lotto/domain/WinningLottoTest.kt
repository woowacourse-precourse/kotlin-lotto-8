package lotto.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class WinningLottoTest {
    @Test
    fun `당첨 로또 번호의 개수가 6개가 아니라면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningLotto(Lotto(listOf(1, 2, 3, 4, 5)), 7)
        }
    }

    @Test
    fun `당첨 로또 번호에 중복된 숫자가 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 5)), 7)
        }
    }

    @Test
    fun `당첨 로또 번호에 보너스 번호가 있으면 예외가 발생한다`() {
        assertThrows<IllegalStateException> {
            WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 6)
        }
    }

    @Test
    fun `당첨 로또 번호가 1~45 사이가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningLotto(Lotto(listOf(0, 1, 2, 3, 4, 5)), 6)
        }
    }

    @Test
    fun `당첨 로또 보너스 번호가 1~45 사이가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 0)
        }
    }

    @Test
    fun `1등 당첨 테스트`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))

        assertThat(winningLotto.calRank(lotto)).isEqualTo(LottoRank.FIRST)
    }

    @Test
    fun `2등 당첨 테스트`() {
        val winningLotto = WinningLotto(Lotto(listOf(1, 2, 3, 4, 5, 6)), 7)
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 7))

        assertThat(winningLotto.calRank(lotto)).isEqualTo(LottoRank.SECOND)
    }
}