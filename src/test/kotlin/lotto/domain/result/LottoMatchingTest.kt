package lotto.domain.result

import lotto.domain.lotto.Lotto
import lotto.domain.lotto.LottoDraw
import lotto.domain.numbers.BonusNumber
import lotto.domain.numbers.Numeric
import lotto.domain.numbers.WinnerNumber
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertInstanceOf
import kotlin.test.Test
import kotlin.test.assertEquals

class LottoMatchingTest {

    private fun lotto() = Lotto(listOf(45, 43, 39, 38, 3, 1))


    @DisplayName("다형성 테스트")
    @Test
    fun `부모 타입은 자식타입들을 담을수 있다"`() {
        // given
        val numbers = assertDoesNotThrow {
            listOf<Numeric>(
                BonusNumber.parseBonusNumber("1"), BonusNumber.parseBonusNumber("2"),
                WinnerNumber(3)
            )
        }

        assertEquals(3, numbers.size)
        assertInstanceOf<BonusNumber>(numbers[0])
        assertInstanceOf<BonusNumber>(numbers[1])
        assertInstanceOf<WinnerNumber>(numbers[2])
    }

    @DisplayName("로또는 스스로 당첨 번호와 보너스 번호를 보고 매칭하는 책임을 가지고 있다")
    @Test
    fun`당첨 번호가 4개 일치하고 보너스 번호는 불일치 할떄`(){
        // given
        val numbers = LottoDraw()
        numbers.addWinningNumber(WinnerNumber(1))
        numbers.addWinningNumber(WinnerNumber(3))
        numbers.addWinningNumber(WinnerNumber(39))
        numbers.addWinningNumber(WinnerNumber(45))
        numbers.addWinningNumber(WinnerNumber(2))
        numbers.addWinningNumber(WinnerNumber(5))
        numbers.addBonusNumber(BonusNumber.parseBonusNumber("8"))


        // when
        val winningTicket = lotto().evaluateMatches(numbers)

        // then
        assertEquals(4, winningTicket.matchCount)
        assertEquals(false, winningTicket.isBonusMatched)
    }

    @Test
    fun`당첨 번호가 1개 일치하고 보너스 번호도 일치 힐떄`(){
        // given
        val numbers = LottoDraw()
        numbers.addWinningNumber(WinnerNumber(1))
        numbers.addWinningNumber(WinnerNumber(2))
        numbers.addWinningNumber(WinnerNumber(5))
        numbers.addWinningNumber(WinnerNumber(7))
        numbers.addWinningNumber(WinnerNumber(9))
        numbers.addWinningNumber(WinnerNumber(10))
        numbers.addBonusNumber(BonusNumber.parseBonusNumber("45"))

        // when
        val winningTicket = lotto().evaluateMatches(numbers)

        // then
        assertEquals(1, winningTicket.matchCount)
        assertEquals(true, winningTicket.isBonusMatched)
    }


}



