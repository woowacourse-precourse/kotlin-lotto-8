package lotto.domain.model

enum class LottoRank(
    val matchCount: Int,
    val winningMoney: Long,
    val bonusMatch: Boolean = false
) {
    FIRST(6, 2_000_000_000),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000),
    FOURTH(4, 50_000),
    FIFTH(3, 5_000),
    MISS(0, 0);

    companion object {
        fun valueOf(matchCount: Int, bonusMatch: Boolean): LottoRank {
            return when (matchCount) {
                6 -> FIRST
                5 -> if (bonusMatch) SECOND else THIRD
                4 -> FOURTH
                3 -> FIFTH
                else -> MISS
            }
        }
    }
}
