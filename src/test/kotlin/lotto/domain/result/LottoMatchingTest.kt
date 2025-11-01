package lotto.domain.result

import lotto.domain.lotto.Lotto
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
                BonusNumber.parseBounceNumber("1"), BonusNumber.parseBounceNumber("2"),
                WinnerNumber.valueOf("3")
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
        val numbers = listOf<Numeric>(
            WinnerNumber.valueOf("1"),
            WinnerNumber.valueOf("3"),
            WinnerNumber.valueOf("39"),
            WinnerNumber.valueOf("45"),
            WinnerNumber.valueOf("2"),
            WinnerNumber.valueOf("5"),
            BonusNumber.parseBounceNumber("8")
        )

        // when
        val winningTicket = lotto().evaluateMatches(numbers)

        // then
        assertEquals(4, winningTicket.matchWinnerNumberCount)
        assertEquals(false, winningTicket.isBonusMatched)
    }

    @Test
    fun`당첨 번호가 1개 일치하고 보너스 번호도 일치 힐떄`(){
        // given
        val numbers = listOf<Numeric>(
            WinnerNumber.valueOf("1"),
            WinnerNumber.valueOf("2"),
            WinnerNumber.valueOf("5"),
            WinnerNumber.valueOf("7"),
            WinnerNumber.valueOf("9"),
            WinnerNumber.valueOf("10"),
            BonusNumber.parseBounceNumber("45"),
        )

        // when
        val winningTicket = lotto().evaluateMatches(numbers)

        // then
        assertEquals(1, winningTicket.matchWinnerNumberCount)
        assertEquals(true, winningTicket.isBonusMatched)
    }


}



