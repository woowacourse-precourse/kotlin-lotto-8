package lotto.service

import lotto.domain.Lotto
import lotto.domain.Rank
import lotto.domain.WinningNumbers
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ResultCalculatorTest {

    @Test
    fun `로또 결과 계산`() {
        val lottos = listOf(
            Lotto(listOf(1, 2, 3, 4, 5, 6)),
            Lotto(listOf(1, 2, 3, 4, 5, 7)),
            Lotto(listOf(10, 11, 12, 13, 14, 15))
        )
        val winningNumbers = WinningNumbers(listOf(1, 2, 3, 4, 5, 6), 7)

        val result = ResultCalculator.calculateResult(lottos, winningNumbers)

        assertEquals(1, result.countOf(Rank.FIRST))
        assertEquals(1, result.countOf(Rank.SECOND))
        assertEquals(1, result.countOf(Rank.MISS))
    }
}