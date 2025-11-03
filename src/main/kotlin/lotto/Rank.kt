package lotto

enum class Rank(
    val matchCount: Int,
    val requiresBonus: Boolean,
    val prizeMoney: Long
) {
    FIRST(6, false, 2_000_000_000L),
    SECOND(5, true, 30_000_000L),
    THIRD(5, false, 1_500_000L),
    FOURTH(4, false, 50_000L),
    FIFTH(3, false, 5_000L),
    MISS(0, false, 0L);

    companion object {
        fun valueOf(matchCount: Int, bonusMatch: Boolean): Rank {
            if (matchCount == SECOND.matchCount && bonusMatch) {
                return SECOND
            }

            return when (matchCount) {
                FIRST.matchCount -> FIRST
                THIRD.matchCount -> THIRD
                FOURTH.matchCount -> FOURTH
                FIFTH.matchCount -> FIFTH
                else -> MISS
            }
        }
    }

}