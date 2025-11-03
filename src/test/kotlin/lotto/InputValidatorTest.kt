package lotto

import lotto.validator.InputValidator
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class InputValidatorTest {
    @Test
    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다")
    fun `구입 금액 단위 검증`() {
        assertThrows<IllegalArgumentException> {
            InputValidator.validatePurchaseAmount("1500")
        }
    }

    @Test
    @DisplayName("구입 금액이 숫자가 아니면 예외가 발생한다")
    fun `구입 금액 숫자 검증`() {
        assertThrows<IllegalArgumentException> {
            InputValidator.validatePurchaseAmount("abc")
        }
    }

    @Test
    @DisplayName("구입 금액이 0원 이하면 예외가 발생한다")
    fun `구입 금액 양수 검증`() {
        assertThrows<IllegalArgumentException> {
            InputValidator.validatePurchaseAmount("0")
        }
    }

    @Test
    @DisplayName("정상적인 구입 금액을 입력하면 금액을 반환한다")
    fun `정상 구입 금액 테스트`() {
        val amount = InputValidator.validatePurchaseAmount("8000")
        assertThat(amount).isEqualTo(8000)
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아니면 예외가 발생한다")
    fun `당첨 번호 개수 검증`() {
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWinningNumbers("1,2,3,4,5")
        }
    }

    @Test
    @DisplayName("당첨 번호에 중복이 있으면 예외가 발생한다")
    fun `당첨 번호 중복 검증`() {
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWinningNumbers("1,2,3,4,5,5")
        }
    }

    @ParameterizedTest
    @ValueSource(strings = ["0,1,2,3,4,5", "1,2,3,4,5,46"])
    @DisplayName("당첨 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    fun `당첨 번호 범위 검증`(input: String) {
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWinningNumbers(input)
        }
    }

    @Test
    @DisplayName("당첨 번호가 숫자가 아니면 예외가 발생한다")
    fun `당첨 번호 형식 검증`() {
        assertThrows<IllegalArgumentException> {
            InputValidator.validateWinningNumbers("1,2,3,4,5,a")
        }
    }

    @Test
    @DisplayName("정상적인 당첨 번호를 입력하면 번호 목록을 반환한다")
    fun `정상 당첨 번호 테스트`() {
        val numbers = InputValidator.validateWinningNumbers("1,2,3,4,5,6")
        assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6)
    }

    @Test
    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다")
    fun `보너스 번호 범위 검증`() {
        val winningNumbers = listOf(1, 2, 3, 4, 5, 6)

        assertThrows<IllegalArgumentException> {
            InputValidator.validateBonusNumber("0", winningNumbers)
        }

        assertThrows<IllegalArgumentException> {
            InputValidator.validateBonusNumber("46", winningNumbers)
        }
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다")
    fun `보너스 번호 중복 검증`() {
        val winningNumbers = listOf(1, 2, 3, 4, 5, 6)

        assertThrows<IllegalArgumentException> {
            InputValidator.validateBonusNumber("1", winningNumbers)
        }
    }

    @Test
    @DisplayName("보너스 번호가 숫자가 아니면 예외가 발생한다")
    fun `보너스 번호 형식 검증`() {
        val winningNumbers = listOf(1, 2, 3, 4, 5, 6)

        assertThrows<IllegalArgumentException> {
            InputValidator.validateBonusNumber("a", winningNumbers)
        }
    }

    @Test
    @DisplayName("정상적인 보너스 번호를 입력하면 번호를 반환한다")
    fun `정상 보너스 번호 테스트`() {
        val winningNumbers = listOf(1, 2, 3, 4, 5, 6)
        val bonusNumber = InputValidator.validateBonusNumber("7", winningNumbers)

        assertThat(bonusNumber).isEqualTo(7)
    }
}