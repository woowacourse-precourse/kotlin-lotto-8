package lotto

import camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest
import camp.nextstep.edu.missionutils.test.NsTest
import lotto.util.ErrorMessages
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class PriceInputTest : NsTest() {
    @Test
    fun `1000원 단위 입력 예외 테스트`() {
        assertSimpleTest {
            runException("1500")
            assertThat(output()).contains(ErrorMessages.format(ErrorMessages.INVALID_PRICE_UNIT))
        }
    }

    @Test
    fun `최소 금액 입력 예외 테스트`() {
        assertSimpleTest {
            runException("500")
            assertThat(output()).contains(ErrorMessages.format(ErrorMessages.PRICE_MINIMUM))
        }
    }

    @Test
    fun `0원 입력 예외 테스트`() {
        assertSimpleTest {
            runException("0")
            assertThat(output()).contains(ErrorMessages.format(ErrorMessages.PRICE_MINIMUM))
        }
    }

    override fun runMain() {
        main()
    }

    companion object {
        private const val ERROR_MESSAGE: String = "[ERROR]"
    }
}