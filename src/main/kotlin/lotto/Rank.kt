package lotto

enum class Rank(
    val matchCount: Int,
    val prize: Long,
    private val requireBonus: Boolean = false
) {
    FIRST(6, 2_000_000_000),
    SECOND(5, 30_000_000, true),
    THIRD(5, 1_500_000),
    FOURTH(4, 50_000),
    FIFTH(3, 5_000);

    companion object {
        fun of(matchCount: Int, bonusMatch: Boolean): Rank? {
            return entries.find { rank ->
                rank.matchCount == matchCount && rank.requireBonus == bonusMatch
            }
        }
    }
}
