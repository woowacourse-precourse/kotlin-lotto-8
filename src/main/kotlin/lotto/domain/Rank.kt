package lotto.domain

enum class Rank(val matchCount: Int, val price: Int, val displayText: String) {
    MISS(0, 0, "불일치"),
    FIFTH(3, 5_000, "3개 일치"),
    FOURTH(4, 50_000, "4개 일치"),
    THIRD(5, 1_500_000, "5개 일치"),
    SECOND(5, 30_000_000, "5개 일치, 보너스 볼 일치"),
    FIRST(6, 2_000_000_000, "6개 일치");

    companion object {
        fun of(matchCount: Int, bonusMatch: Boolean): Rank {
            if (matchCount == 6) return FIRST
            if (matchCount == 5 && bonusMatch) return SECOND
            if (matchCount == 5) return THIRD
            if (matchCount == 4) return FOURTH
            if (matchCount == 3) return FIFTH
            return MISS
        }
    }
}