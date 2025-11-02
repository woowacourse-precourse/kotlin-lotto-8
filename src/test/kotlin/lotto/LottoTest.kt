package lotto

import lotto.util.InputValidator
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
    fun `1~45가 아닌 경우 테스트`() {
        assertThrows<IllegalArgumentException> {
            Lotto(listOf(0, 2, 3, 4, 5, 46))
        }
    }

    @Test
    fun `보너스 번호와 당첨 번호가 중복인 경우`() {
        assertThrows<IllegalArgumentException> {
            InputValidator.validateBonusNumberInput("6", listOf(1, 2, 3, 4, 5, 6))
        }
    }
}
