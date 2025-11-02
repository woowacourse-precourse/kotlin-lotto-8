package lotto.model


enum class Rank(
    val matchCount: Int,
    val prize: Int,
    val requireBonus: Boolean = false
) {
    FIRST(6, 2000000000),
    SECOND(5, 30000000,true),
    THIRD(5, 1500000),
    FOURTH(4, 50000),
    FIFTH(3, 5000),
    NONE(0, 0);

    companion object {
        fun getRankFromMatch(matchCount: Int, bonusMatch: Boolean): Rank {
            if (matchCount == 5 && bonusMatch) {
                return SECOND
            }
            return entries.firstOrNull {
                it.matchCount == matchCount && !it.requireBonus
            } ?: NONE
        }
    }
}
