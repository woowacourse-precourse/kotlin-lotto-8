package lotto.domain.result



import lotto.exception.ErrorMessage.*
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

class WinnerNumberTest {

    @DisplayName("WinnerNumber로 객체화 한다.")
    @Test
    fun `문자열 당첨 번호 토큰을 WinnerNumber로 객체화한다`() {

        //given
        val tokens = "1,2,3,4,5,6".split(",")

        // when
        val winnerNumbers = assertDoesNotThrow<List<WinnerNumber>> { tokens.map { it -> WinnerNumber.valueOf(it) } }

        // then
        assertEquals(6, winnerNumbers.size)
        assertEquals(listOf(1, 2, 3, 4, 5, 6), winnerNumbers.map { it.value })

    }

    @DisplayName("당첨 번호는 로또 번호 범위에 속해야한다")
    @ParameterizedTest(name = "범위 밖 입력: \"{0}\"")
    @ValueSource(strings = ["0", "46", "-1", "100"])
    fun `당첨 번호는 로또 번호 번호 1과 45 사이에 있지 않으면 예외 처리한다`(invalid: String) {

        //given
        val tokens = listOf("1", "2", "3", "4", "5", invalid)

        // when
        val error = assertThrows<IllegalArgumentException> { tokens.map { it -> WinnerNumber.valueOf(it) } }

        // then
        val ex = assertEquals(LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45.message, error.message)
    }

    @DisplayName("당첨 번호는 숫자만 입력해야 한다.")
    @ParameterizedTest(name = "비숫자 입력 입력: \"{0}\"")
    @ValueSource(strings = ["pobi"])
    fun `당첨 번호는 숫자가 아니면 예외 차리`(invalid: String) {

        //given
        val tokens = listOf("1", "2", "3", "4", "5", invalid)

        // when
        val error = assertThrows<IllegalArgumentException> { tokens.map { it -> WinnerNumber.valueOf(it) } }

        // then
        val ex = assertEquals(INVALID_NUMBER_INPUT.message, error.message)
    }


    @JvmInline
    value class WinnerNumber private constructor(val value: Int) {
        init {
            require(value in 1..45) { LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45.message }
        }

        companion object {
            fun valueOf(value: String): WinnerNumber {
                val number = value.trim().toIntOrNull()
                require(number != null) { INVALID_NUMBER_INPUT.message }
                return WinnerNumber(number)
            }
        }
    }
}