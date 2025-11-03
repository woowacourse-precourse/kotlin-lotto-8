package lotto.domain.result

import lotto.domain.numbers.BonusNumber
import lotto.exception.ErrorMessage
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class BonusNumberTest {

    @ParameterizedTest(name = "유효 입력: \"{0}\"")
    @ValueSource(strings = ["1", "7", "45", "12"])
    @DisplayName("보너스 번호가 정상일 때")
    fun `보너스 번호가 정상일 떄`(input: String) {
        val bn = BonusNumber.parseBonusNumber(input)
        val n = bn.asInt()
        Assertions.assertTrue(n in 1..45)
    }

    @ParameterizedTest(name = "범위 밖 입력: \"{0}\"")
    @ValueSource(strings = ["0", "46", "-1", "100"])
    @DisplayName("보너스 번호가 범위 밖일 때")
    fun `보너스 번호가 범위 밖일 때`(input: String) {
        val ex = Assertions.assertThrows(IllegalArgumentException::class.java) {
            BonusNumber.parseBonusNumber(input)
        }
        Assertions.assertEquals(
            ErrorMessage.LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45.message,
            ex.message
        )
    }

    @ParameterizedTest(name = "비숫자 입력: \"{0}\"")
    @ValueSource(strings = ["", "pobi", "4a", "1,2"])
    @DisplayName("보너스 번호가 숫자가 아닐 때")
    fun `보너스 번호가 숫자가 아닐 때`(input: String) {
        val ex = Assertions.assertThrows(IllegalArgumentException::class.java) {
            BonusNumber.parseBonusNumber(input)
        }
        Assertions.assertEquals(ErrorMessage.INVALID_NUMBER_INPUT.message, ex.message)
    }

}