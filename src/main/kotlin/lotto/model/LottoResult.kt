package lotto.model

import lotto.util.Constants.MAX_MATCH_COUNT
import lotto.util.Constants.MIN_MATCH_COUNT
import lotto.util.ErrorMessages.ERROR_MATCH_COUNT

enum class LottoResult(
    val prize: Long,
    val matchCount: Int,
    val requiresBonus: Boolean = false,
    val description: String,
) {
    FIRST(
        prize = 2_000_000_000L,
        matchCount = 6,
        description = "6개 일치",
    ),
    SECOND(
        prize = 30_000_000L,
        matchCount = 5,
        requiresBonus = true,
        description = "5개 일치, 보너스 볼 일치",
    ),
    THIRD(
        prize = 1_500_000L,
        matchCount = 5,
        description = "5개 일치",
    ),
    FOURTH(
        prize = 50_000L,
        matchCount = 4,
        description = "44개 일치",
    ),
    FIFTH(
        prize = 5000L,
        matchCount = 3,
        description = "3개 일치",
    ),
    MISS(
        prize = 0L,
        matchCount = 0,
        description = "낙첨",
    );

    companion object {
        fun of(matchCount: Int, hasBonus: Boolean): LottoResult {
            check(matchCount in MIN_MATCH_COUNT..MAX_MATCH_COUNT) { ERROR_MATCH_COUNT }

            if (matchCount == 5 && hasBonus) return SECOND

            return entries.find { it.matchCount == matchCount && !it.requiresBonus } ?: MISS
        }
    }
}
