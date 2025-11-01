package lotto.domain

enum class Rank(val matchCount: Int, val price: Int) {
    MISS(0, 0),
    FIFTH(3, 5_000),
    FOURTH(4, 50_000),
    THIRD(5, 1_500_000),
    SECOND(5, 30_000_000),
    FIRST(6, 2_000_000_000);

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