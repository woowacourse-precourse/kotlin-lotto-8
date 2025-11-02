package lotto.service

import lotto.util.FakeLottoNumberGenerator
import org.junit.jupiter.api.Test
import org.assertj.core.api.Assertions.assertThat
import lotto.domain.LottoRank
import lotto.domain.PurchaseAmount
import lotto.util.TestConstants

class LottoServiceTest {
    @Test
    fun `로또 진행 과정을 테스트한다`() {

        // given
        val fakeLottoGenerator = FakeLottoNumberGenerator(LOTTO_NUMBER)
        val lottoService = LottoService(fakeLottoGenerator)
        val purchaseAmount = PurchaseAmount(TestConstants.TEST_PURCHASE_AMOUNT)

        val expectedRankCount = mapOf(
            LottoRank.FIRST to 1,
            LottoRank.SECOND to 1,
            LottoRank.THIRD to 1,
            LottoRank.FOURTH to 1,
            LottoRank.FIFTH to 1
        )
        val expectedPrize = LottoRank.FIRST.prizeAmount + LottoRank.SECOND.prizeAmount +
                LottoRank.THIRD.prizeAmount + LottoRank.FOURTH.prizeAmount +
                LottoRank.FIFTH.prizeAmount

        val expectedProfitRate = (expectedPrize.toDouble() / purchaseAmount.value) * 100

        // when
        val generatedLottos = lottoService.generateLottos(purchaseAmount)
        val result = lottoService.play(
            generatedLottos, purchaseAmount,
            TestConstants.TEST_WINNING_NUMBERS,
            TestConstants.TEST_BONUS_NUMBER
        )

        // then
        assertThat(result.rankCount).isEqualTo(expectedRankCount)
        assertThat(result.purchaseAmount).isEqualTo(purchaseAmount.value)
        assertThat(result.totalPrize).isEqualTo(expectedPrize)
        assertThat(result.profitRate).isEqualTo(expectedProfitRate)
    }

    private companion object {
        private val LOTTO_NUMBER = listOf(
            listOf(1, 2, 3, 4, 5, 6),
            listOf(1, 2, 3, 4, 5, 7),
            listOf(1, 2, 3, 4, 5, 8),
            listOf(1, 2, 3, 4, 10, 11),
            listOf(1, 2, 3, 10, 11, 12),
            listOf(20, 21, 22, 23, 24, 25)
        )
    }
}
