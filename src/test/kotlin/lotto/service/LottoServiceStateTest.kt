package lotto.service

import lotto.domain.NumbersProvider
import lotto.domain.Price
import lotto.domain.lotto.LottoNumberGenerator
import lotto.exception.ErrorMessage
import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import kotlin.test.assertEquals

class LottoServiceStateTest {

    private val price = Price.parse("7000")

    class FixedNumberProvider : NumbersProvider {
        override fun generateNumber(): MutableList<Int> {
            return mutableListOf(1, 2, 3, 4, 5, 6)
        }
    }


    private lateinit var service: LottoService

    @BeforeEach
    fun setUp() {

        service = LottoService(price, LottoNumberGenerator(FixedNumberProvider()))
    }

    @Test
    fun `로또 티켓 구매 전에 당첨 번호를 입력하면 IllegalStateException 예외 처리`() {
        val e = assertThrows<IllegalStateException> {
            service.pickWinnerNumbers("1,2,3,4,5,6")
        }
        assertEquals(ErrorMessage.TICKETS_MUST_BE_PURCHASED_FIRST.message, e.message)
    }

    @Test
    fun `티켓 구매 후, 당첨 번호 입력 전에 보너스 번호를 입력하면  IllegalStateException 예외 처리`() {
        service.purchaseLottoTickets()
        val e = assertThrows<IllegalStateException> {
            service.pickBonusNumber("7")
        }
        assertEquals(ErrorMessage.WINNING_NUMBERS_MUST_BE_SET_FIRST.message, e.message)
    }

    @Test
    fun `당첨 번호를 입력하기 전에 보너스 번호를 먼저 입력하면 IllegalStateException 예외 처리`() {
        service.purchaseLottoTickets()
        val error = assertThrows<IllegalStateException> { service.pickBonusNumber("1") }
        assertEquals(ErrorMessage.WINNING_NUMBERS_MUST_BE_SET_FIRST.message, error.message)
    }

    @Test
    fun `정상 작동`() {
        service.purchaseLottoTickets()
        service.pickWinnerNumbers("1,2,3,4,5,6")
        service.pickBonusNumber("7")
        assertDoesNotThrow { service.evaluateResults() }
    }

    @Test
    fun `티켓을 두 번 구매 시도하면 IllegalStateException 예외 처리`() {
        service.purchaseLottoTickets()
        val e = assertThrows<IllegalStateException> { service.purchaseLottoTickets() }
        assertEquals(ErrorMessage.TICKETS_ALREADY_PURCHASED.message, e.message)
    }
}
