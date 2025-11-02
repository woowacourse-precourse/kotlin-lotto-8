package lotto.domain

import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.Arguments
import org.junit.jupiter.params.provider.MethodSource
import java.util.stream.Stream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoRankTest {
    @ParameterizedTest
    @MethodSource("provideMatchCountAndBoolean")
    fun `매칭 개수와 보너스 여부에 따라 등수를 반환한다`(
        matchCount: Int,
        isMatchBonus: Boolean,
        expected: LottoRank
    ) {
        // when
        val result = LottoRank.of(matchCount, isMatchBonus)

        // then
        assertThat(result).isEqualTo(expected)
    }

    @Test
    fun `매칭 개수가 2개 이하일 경우 null을 반환한다`() {

        // when
        val result = LottoRank.of(MATCH_COUNT_TWO, false)

        // then
        assertThat(result).isNull()
    }

    @ParameterizedTest
    @MethodSource("providePrizeAmount")
    fun `등수에 따라 상금을 반환한다`(rank: LottoRank, expectedPrize: Long) {

        // when
        val prize = rank.prizeAmount

        // then
        assertThat(prize).isEqualTo(expectedPrize)
    }


    private companion object {
        @JvmStatic
        fun provideMatchCountAndBoolean(): Stream<Arguments> {
            return Stream.of(
                Arguments.of(MATCH_COUNT_SIX, false, LottoRank.FIRST),
                Arguments.of(MATCH_COUNT_FIVE, true, LottoRank.SECOND),
                Arguments.of(MATCH_COUNT_FIVE, false, LottoRank.THIRD),
                Arguments.of(MATCH_COUNT_FOUR, false, LottoRank.FOURTH),
                Arguments.of(MATCH_COUNT_THREE, false, LottoRank.FIFTH)
            )
        }

        @JvmStatic
        fun providePrizeAmount(): Stream<Arguments> {
            return Stream.of(
                Arguments.of(LottoRank.FIRST, FIRST_PRIZE),
                Arguments.of(LottoRank.SECOND, SECOND_PRIZE),
                Arguments.of(LottoRank.THIRD, THIRD_PRIZE),
                Arguments.of(LottoRank.FOURTH, FOURTH_PRIZE),
                Arguments.of(LottoRank.FIFTH, FIFTH_PRIZE)
            )
        }

        private const val MATCH_COUNT_SIX = 6
        private const val MATCH_COUNT_FIVE = 5
        private const val MATCH_COUNT_FOUR = 4
        private const val MATCH_COUNT_THREE = 3
        private const val MATCH_COUNT_TWO = 2

        private const val FIRST_PRIZE = 2_000_000_000
        private const val SECOND_PRIZE = 30_000_000
        private const val THIRD_PRIZE = 1_500_000
        private const val FOURTH_PRIZE = 50_000
        private const val FIFTH_PRIZE = 5_000
    }
}
