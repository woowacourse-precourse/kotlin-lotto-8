package lotto.domain

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.assertj.core.api.Assertions.assertThat

class LottoTest {
    @Test
    fun `로또 번호의 개수가 6개가 넘어가면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto.from(OVER_LOTTO_SIZE)
        }
    }

    // TODO: 테스트가 통과하도록 프로덕션 코드 구현
    @Test
    fun `로또 번호에 중복된 숫자가 있으면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto.from(DUPLICATION_LOTTO)
        }
    }

    @Test
    fun `1~45까지의 로또 번호가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto.from(LOTTO_RANGE)
        }
    }

    @Test
    fun `로또 번호의 개수가 6개 미만이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            Lotto.from(UNDER_LOTTO_SIZE)
        }
    }

    @Test
    fun `로또 번호가 6개이고 중복이 없으면 정상 생성된다`() {
        val lotto = Lotto.from(NORMAL_LOTTO)

        assertThat(lotto).isNotNull()
    }

    @Test
    fun `생성된 로또 번호가 정렬이 되어 반환한다`() {
        val lotto = Lotto.from(NOT_SORT_LOTTO)

        assertThat(lotto.toString()).isEqualTo(SORTED_LOTTO)
    }

    private companion object {
        private val OVER_LOTTO_SIZE = listOf(1, 2, 3, 4, 5, 6, 7)
        private val DUPLICATION_LOTTO = listOf(1, 2, 3, 4, 5, 5)
        private val UNDER_LOTTO_SIZE = listOf(1, 2, 3, 4, 5)
        private val NORMAL_LOTTO = listOf(1, 2, 3, 4, 5, 6)
        private val NOT_SORT_LOTTO = listOf(6, 4, 5, 1, 3, 2)
        private val LOTTO_RANGE = listOf(0, 1, 2, 3, 4, 5)
        private const val SORTED_LOTTO = "[1, 2, 3, 4, 5, 6]"
    }
}