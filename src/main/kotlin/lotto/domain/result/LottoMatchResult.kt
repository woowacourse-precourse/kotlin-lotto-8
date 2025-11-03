package lotto.domain.result

import lotto.domain.Price
import lotto.domain.dto.LottoMatchResultDto
import lotto.domain.dto.LottoResultDto
import lotto.domain.lotto.LottoRank
import java.math.BigDecimal
import java.math.RoundingMode


class LottoMatchResult(private val price: Price) {

    private var totalPayout = 0L

    private val counts = mutableMapOf<LottoRank, Int>(
        LottoRank.MATCH_3 to 0, LottoRank.MATCH_4 to 0, LottoRank.MATCH_5 to 0,
        LottoRank.MATCH_6 to 0,
        LottoRank.MATCH_5_WITH_BONUS to 0
    )

    fun record(lottoMatchResultDto: LottoMatchResultDto) {
        val numberCount = lottoMatchResultDto.matchCount
        when {
            numberCount == 3 -> accumulate(LottoRank.MATCH_3)

            numberCount == 4 -> accumulate(LottoRank.MATCH_4)

            numberCount == 5 && !lottoMatchResultDto.isBonusMatched -> accumulate(LottoRank.MATCH_5)

            numberCount == 5 && lottoMatchResultDto.isBonusMatched -> accumulate(LottoRank.MATCH_5_WITH_BONUS)

            numberCount == 6 -> accumulate(LottoRank.MATCH_6)
        }
    }

    private fun accumulate(lottoRank: LottoRank) {
        counts.put(lottoRank, counts.getOrDefault(lottoRank, 0) + 1)
        totalPayout += lottoRank.payoutRate
    }

    fun toResultDto(): LottoResultDto {
        val winningResult = LottoRank.entries.map { rank -> counts.getOrDefault(rank, 0) }
        val percentBd = BigDecimal(totalPayout)
            .multiply(BigDecimal(100))
            .divide(BigDecimal(price.value), 2, RoundingMode.HALF_UP)
        val percentRounded = percentBd.toDouble()
        return LottoResultDto(winningResult, percentRounded)
    }
}