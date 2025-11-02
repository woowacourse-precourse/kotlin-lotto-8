package lotto.domain

enum class LottoRank(
    val matchCount: Int,
    val prizeAmount: Long,
    val description: String,
    val bonus: Boolean = false
) {
    FIFTH(3, 5_000, "3개 일치 (5,000원)"),
    FOURTH(4, 50_000, "4개 일치 (50,000원)"),
    THIRD(5, 1_500_000, "5개 일치 (1,500,000원)"),
    SECOND(5, 30_000_000, "5개 일치, 보너스 볼 일치 (30,000,000원)", true),
    FIRST(6, 2_000_000_000, "6개 일치 (2,000,000,000원)"),
    NONE(0, 0, "꽝");

    companion object {
        fun of(matchCount: Int, bonus: Boolean): LottoRank? {
            if (matchCount == FIRST.matchCount) return FIRST
            if (matchCount == SECOND.matchCount) {
                return if (bonus) SECOND else THIRD
            }
            if (matchCount == FOURTH.matchCount) return FOURTH
            if (matchCount == FIFTH.matchCount) return FIFTH
            return null
        }
    }
}