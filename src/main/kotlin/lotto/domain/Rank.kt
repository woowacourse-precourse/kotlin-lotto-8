package lotto.domain

enum class Rank(
    val matchCount: Int,
    val prize: Long,
    val requiresBonus: Boolean = false
) {
    FIRST(6, 2_000_000_000, false),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000, false),
    FOURTH(4, 50_000, false),
    FIFTH(3, 5_000, false),
    NONE(0, 0, false);

    companion object {
        fun valueOf(matchCount: Int, bonusMatch: Boolean): Rank {
            return entries.firstOrNull {
                it.matchCount == matchCount && it.requiresBonus == bonusMatch
            } ?: NONE
        }
    }

    fun getDescription(): String {
        if (this == NONE) return ""

        val bonusText = if (requiresBonus) ", 보너스 볼 일치" else ""
        return "${matchCount}개 일치$bonusText (${formatPrize()}원)"
    }

    private fun formatPrize(): String {
        return "%,d".format(prize)
    }
}