package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class WinningNumberTest {
    @Test
    @DisplayName("정상적인 당첨 번호 입력")
    fun `정상 당첨 번호 입력`() {
        val input = "1,2,3,4,5,6"
        assertThat(validateWinningNumbers(input)).isEqualTo(listOf(1, 2, 3, 4, 5, 6))
    }

    @Test
    @DisplayName("공백이 포함된 당첨 번호 입력")
    fun `공백 포함 당첨 번호 입력`() {
        val input = " 1, 2   ,3,4,5,6 "
        assertThat(validateWinningNumbers(input)).isEqualTo(listOf(1, 2, 3, 4, 5, 6))
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아닐 때 예외 발생")
    fun `당첨 번호 개수 예외`() {
        val input = "1,2,3,4,5"
        assertThrows<IllegalArgumentException> {
            validateWinningNumbers(input)
        }
    }

    @Test
    @DisplayName("당첨 번호에 숫자가 아닌 값이 있을 때 예외 발생")
    fun `당첨 번호 숫자 아닌 값 예외`() {
        val input = "1,2,3,4,5,a"
        assertThrows<IllegalArgumentException> {
            validateWinningNumbers(input)
        }
    }

    @Test
    @DisplayName("당첨 번호에 중복된 숫자가 있을 때 예외 발생")
    fun `당첨 번호 중복 예외`() {
        val input = "1,2,3,4,5,5"
        assertThrows<IllegalArgumentException> {
            validateWinningNumbers(input)
        }
    }
    
    @ParameterizedTest
    @ValueSource(strings = ["1,2,3,4,5,46", "0,1,2,3,4,5"])
    @DisplayName("당첨 번호가 1~45 범위를 벗어날 때 예외 발생")
    fun `당첨 번호 범위를 벗어날 때 예외`(input: String) {
        assertThrows<IllegalArgumentException> {
            validateWinningNumbers(input)
        }
    }

}