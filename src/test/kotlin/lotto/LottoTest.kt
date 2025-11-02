package lotto

import org.assertj.core.api.Assertions.assertThat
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
    fun `로또 번호가 6개 미만`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5))
        }
    }

    @Test
    fun `로또 번호가 빈 리스트`() {
        assertThrows<IllegalArgumentException> {
            Lotto(emptyList())
        }
    }

    @Test
    fun `로또 번호가 1보다 작은 숫자`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(0, 2, 3, 4, 5, 6))
        }
    }

    @Test
    fun `로또 번호가 45보다 큰 숫자`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5, 46))
        }
    }

    @Test
    fun `로또 번호에 음수`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(-1, 2, 3, 4, 5, 6))
        }
    }

    @Test
    fun `로또 번호에 중복`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5, 5))
        }
    }

    @Test
    fun `로또 번호가 범위를 벗어남`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(1, 2, 3, 4, 5, 46))
        }
    }

    @Test
    fun `6개의 서로 다른 숫자로 로또가 생성`() {
        val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
        assertThat(lotto.getNumbers()).hasSize(6)
        assertThat(lotto.getNumbers()).containsExactlyInAnyOrder(1, 2, 3, 4, 5, 6)
    }

    @Test
    fun `로또 번호로 생성된 객체의 toString은 정렬된 상태로 출력됨`() {
        val lotto = Lotto(listOf(6, 5, 4, 3, 2, 1))
        assertThat(lotto.toString()).isEqualTo("[1, 2, 3, 4, 5, 6]")
    }

    @Test
    fun `getNumbers는 원본 리스트를 반환`() {
        val original = listOf(6, 5, 4, 3, 2, 1)
        val lotto = Lotto(original)
        assertThat(lotto.getNumbers()).isEqualTo(original)
    }

    @Test
    fun `통합`() {
        val numbers = listOf(1, 15, 23, 31, 39, 44)

        val lotto = Lotto(numbers)

        assertThat(lotto.getNumbers()).hasSize(6)
        assertThat(lotto.getNumbers()).containsExactlyInAnyOrderElementsOf(numbers)
        assertThat(lotto.toString()).isEqualTo("[1, 15, 23, 31, 39, 44]")
        assertThat(lotto.getNumbers().all { it in 1..45 }).isTrue()
        assertThat(lotto.getNumbers().distinct()).hasSize(6)
    }
}
