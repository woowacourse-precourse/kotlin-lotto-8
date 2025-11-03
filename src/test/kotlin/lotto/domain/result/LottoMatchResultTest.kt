package lotto.domain.result


import lotto.domain.Price
import lotto.domain.lotto.Lotto
import lotto.domain.lotto.LottoDraw
import lotto.domain.numbers.BonusNumber
import lotto.domain.numbers.WinnerNumber
import kotlin.test.Test
import kotlin.test.assertEquals

class LottoMatchResultTest {

    private lateinit var lottos : MutableList<Lotto>

    @Test
    fun `테크 코스에 예시에 있는 로또 매칭 결과`() {
        // given
        lottos = mutableListOf<Lotto>(
            Lotto(listOf(8, 21, 23, 41, 42, 43)),
            Lotto(listOf(3, 5, 11, 16, 32, 38)),
            Lotto(listOf(7, 11, 16, 35, 36, 44)),
            Lotto(listOf(1, 8, 11, 31, 41, 42)),
            Lotto(listOf(13, 14, 16, 38, 42, 45)),
            Lotto(listOf(7, 11, 30, 40, 42, 43)),
            Lotto(listOf(2, 13, 22, 32, 38, 45)),
            Lotto(listOf(1, 3, 5, 14, 22, 45)),
        )

        val lottoMatchResult = LottoMatchResult(Price.parse("8000"))

        val numbers = LottoDraw()

        numbers.addWinningNumber(WinnerNumber(1))
        numbers.addWinningNumber(WinnerNumber(2))
        numbers.addWinningNumber(WinnerNumber(3))
        numbers.addWinningNumber(WinnerNumber(4))
        numbers.addWinningNumber(WinnerNumber(5))
        numbers.addWinningNumber(WinnerNumber(6))
        numbers.addBonusNumber(BonusNumber.parseBonusNumber("7"))


        for (lotto in lottos) {
            val lottoMatchResultDto = lotto.evaluateMatches(numbers)
            lottoMatchResult.record(lottoMatchResultDto)
        }

        //when
        val (list, percentRounded) = lottoMatchResult.toResultDto()

        //then
        assertEquals(62.50, percentRounded)
        assertEquals(listOf<Int>(1, 0, 0, 0, 0), list)

    }

    @Test
    fun `로또 매칭 결과가 모두 당첨 된 결과 일때`() {
        // given
        lottos = mutableListOf<Lotto>(
            Lotto(listOf(8, 21, 23, 41, 42, 43)),// 일치 안되는 케이스
            Lotto(listOf(3, 5, 11, 16, 32, 38)), // 일치 안되는 케이스
            Lotto(listOf(1, 2, 13, 35, 36, 44)),// 일치 안되는 케이스
            Lotto(listOf(1, 2, 3, 31, 41, 42)),// 3개 일치
            Lotto(listOf(1, 2, 3, 4, 42, 45)),// 4개 일치
            Lotto(listOf(1, 2, 3, 4, 5, 43)),// 5개 일치
            Lotto(listOf(1, 2, 4, 5, 6, 7)), // 5개 일치, 보너스 볼 일치 일떄
            Lotto(listOf(1, 2, 3, 4, 5, 6)), // 6개 일치
        )

        val lottoMatchResult = LottoMatchResult(Price.parse("8000"))
        val numbers = LottoDraw()

        numbers.addWinningNumber(WinnerNumber(1))
        numbers.addWinningNumber(WinnerNumber(2))
        numbers.addWinningNumber(WinnerNumber(3))
        numbers.addWinningNumber(WinnerNumber(4))
        numbers.addWinningNumber(WinnerNumber(5))
        numbers.addWinningNumber(WinnerNumber(6))
        numbers.addBonusNumber(BonusNumber.parseBonusNumber("7"))


        for (lotto in lottos) {
            val lottoMatchResultDto = lotto.evaluateMatches(numbers)
            lottoMatchResult.record(lottoMatchResultDto)
        }

        //when
        val (list, percentRounded) = lottoMatchResult.toResultDto()
        //then
        assertEquals(25_394_437.50, percentRounded)
        assertEquals(listOf<Int>(1, 1, 1, 1, 1), list)

    }

    @Test
    fun `로또 매칭 결과가 모두 당첨 되지 않을때`() {
        // given
        lottos = mutableListOf<Lotto>(
            Lotto(listOf(8, 21, 23, 41, 42, 43)),
            Lotto(listOf(3, 5, 11, 16, 32, 38)),
            Lotto(listOf(11, 12, 13, 35, 36, 44)),
            Lotto(listOf(14, 15, 16, 17, 18, 19)),
            Lotto(listOf(20, 21, 22, 23, 24, 25)),
            Lotto(listOf(26, 27, 28, 29, 30, 33)),
            Lotto(listOf(31, 32, 33, 34, 35, 36)),
            Lotto(listOf(37, 38, 39, 40, 41, 42)),
        )

        val lottoMatchResult = LottoMatchResult(Price.parse("8000"))
        val numbers = LottoDraw()

        numbers.addWinningNumber(WinnerNumber(1))
        numbers.addWinningNumber(WinnerNumber(2))
        numbers.addWinningNumber(WinnerNumber(3))
        numbers.addWinningNumber(WinnerNumber(4))
        numbers.addWinningNumber(WinnerNumber(5))
        numbers.addWinningNumber(WinnerNumber(6))
        numbers.addBonusNumber(BonusNumber.parseBonusNumber("7"))

        for (lotto in lottos) {
            val lottoMatchResultDto = lotto.evaluateMatches(numbers)
            lottoMatchResult.record(lottoMatchResultDto)
        }

        //when
        val (list, percentRounded) = lottoMatchResult.toResultDto()
        //then
        assertEquals(0.0, percentRounded)
        assertEquals(listOf<Int>(0, 0, 0, 0, 0), list)

    }
}