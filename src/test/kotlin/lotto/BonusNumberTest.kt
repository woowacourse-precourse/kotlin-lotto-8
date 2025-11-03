package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class BonusNumberTest {
    private val winningLotto = Lotto(listOf(1, 2, 3, 4, 5, 6))

    @Test
    @DisplayName("정상적인 보너스 번호 입력")
    fun `정상 보너스 번호 입력`() {
        val input = "7"
        assertThat(validateBonusNumber(input, winningLotto)).isEqualTo(7)
    }

    @Test
    @DisplayName("공백이 포함된 보너스 번호 입력")
    fun `공백 포함 보너스 번호 입력`() {
        val input = " 7  "
        assertThat(validateBonusNumber(input, winningLotto)).isEqualTo(7)
    }

    @Test
    @DisplayName("보너스 번호가 숫자가 아닐 때 예외 발생")
    fun `보너스 번호 숫자 아닌 값 예외`() {
        val input = "a"
        assertThrows<IllegalArgumentException> {
            validateBonusNumber(input, winningLotto)
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["0", "46"])
    @DisplayName("보너스 번호가 1~45 범위를 벗어날 때 예외 발생")
    fun `보너스 번호 범위를 벗어날 때 예외`(input: String) {
        assertThrows<IllegalArgumentException> {
            validateBonusNumber(input, winningLotto)
        }
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복될 때 예외 발생")
    fun `보너스 번호 중복 예외`() {
        val input = "6"
        assertThrows<IllegalArgumentException> {
            validateBonusNumber(input, winningLotto)
        }
    }

    @Test
    @DisplayName("보너스 번호가 null이거나 빈 값일 때 예외 발생")
    fun `보너스 번호 빈 값 예외`() {
        assertThrows<IllegalArgumentException> {
            validateBonusNumber(null, winningLotto)
        }
        assertThrows<IllegalArgumentException> {
            validateBonusNumber("", winningLotto)
        }
    }

}