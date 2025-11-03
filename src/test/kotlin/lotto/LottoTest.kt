package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows


class LottoTest {

    @Test
    fun `로또 번호의 개수가 6개가 아니면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5)) // 5개
        }
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5, 6, 7)) // 7개
        }
    }

    @Test
    fun `로또 번호에 중복된 숫자가 있으면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 3, 4, 5))
        }
    }

    @Test
    fun `로또 번호가 1 이상 45 이하의 숫자가 아니면 예외 발생`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(0, 2, 3, 4, 5, 6))  // 0
        }
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5, 46)) // 46
        }
    }

    @Test
    fun `로또 번호는 생성 시 자동 정렬된다`() {
        val lotto = Lotto(listOf(6, 1, 3, 2, 5, 4))
        assertThat(lotto.numbersList).isEqualTo(listOf(1, 2, 3, 4, 5, 6))
    }

    @Test
    fun `당첨 번호와 일치하는 개수를 세는 기능`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        val winningNumbers = listOf(1, 2, 3, 10, 11, 12)
        assertThat(lotto.countMatch(winningNumbers)).isEqualTo(3)
    }

    @Test
    fun `보너스 번호가 포함되어 있는지 확인`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        assertThat(lotto.hasBonus(6)).isTrue()
        assertThat(lotto.hasBonus(7)).isFalse()
    }

    @Test
    fun `RANK 결정 기능 테스트`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        val winning = listOf(1, 2, 3, 4, 5, 6)
        val bonus = 7

        val rank = Rank.valueOf(lotto.countMatch(winning), lotto.hasBonus(bonus))
        assertThat(rank).isEqualTo(Rank.FIRST)
    }
}