package lotto

import lotto.domain.Lotto
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class LottoTest {
    @Test
    fun `로또 번호의 개수가 6개가 넘어가면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5, 6, 7))
        }
    }

    @Test
    fun `로또 번호에 중복된 숫자가 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5, 5))
        }
    }

    @Test
    @DisplayName("로또 번호가 1부터 45 사이가 아니면 예외가 발생한다")
    fun `로또 번호가 범위를 벗어나면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(0, 1, 2, 3, 4, 5))
        }

        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5, 46))
        }
    }

    @Test
    @DisplayName("로또 번호를 오름차순으로 정렬하여 반환한다")
    fun `로또 번호 정렬 테스트`() {
        val lotto = Lotto(listOf(6, 3, 1, 5, 2, 4))
        assertThat(lotto.getNumbers()).containsExactly(1, 2, 3, 4, 5, 6)
    }

    @Test
    @DisplayName("당첨 번호와 일치하는 번호의 개수를 반환한다")
    fun `당첨 번호 일치 개수 확인`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        val winningNumbers = listOf(1, 2, 3, 7, 8, 9)

        assertThat(lotto.countMatchingNumbers(winningNumbers)).isEqualTo(3)
    }

    @Test
    @DisplayName("보너스 번호 포함 여부를 확인한다")
    fun `보너스 번호 포함 확인`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))

        assertThat(lotto.containsBonus(1)).isTrue
        assertThat(lotto.containsBonus(7)).isFalse
    }

    @Test
    @DisplayName("로또 번호가 정확히 6개일 때 생성된다")
    fun `정상적인 로또 생성`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        assertThat(lotto.getNumbers()).hasSize(6)
    }
}