package lotto.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class LottoTest {
    @Test
    @DisplayName("Lotto 생성 성공")
    fun `Lotto 생성 성공`() {
        val numbers = intArrayOf(1, 2, 3, 4, 5, 6)
        val lotto = Lotto(numbers)

        assertThat(lotto.getSortedNumbers()).isEqualTo(listOf(1, 2, 3, 4, 5, 6))
    }

    @Test
    @DisplayName("번호가 6개가 아니면 예외가 발생한다")
    fun `번호 개수 예외`() {
        assertThrows<IllegalArgumentException> {
            Lotto(intArrayOf(1, 2, 3, 4, 5))
        }
    }

    @Test
    @DisplayName("번호가 범위를 벗어나면 예외가 발생한다")
    fun `번호 범위 예외`() {
        assertThrows<IllegalArgumentException> {
            Lotto(intArrayOf(1, 2, 3, 4, 5, 46))
        }
    }

    @Test
    @DisplayName("로또 번호의 개수가 6개가 넘어가면 예외가 발생한다")
    fun `로또 번호의 개수가 6개가 넘어가면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto(intArrayOf(1, 2, 3, 4, 5, 6, 7))
        }
    }

    @Test
    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다")
    fun `로또 번호에 중복된 숫자가 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto(intArrayOf(1, 2, 3, 4, 5, 5))
        }
    }
}
