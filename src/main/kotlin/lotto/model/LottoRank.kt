package lotto.model

enum class LottoRank(val matchCount: Int, val prizeMoney: Long, val matchMessage: String, val needsBonus: Boolean = false) {
	FIRST(6, 2_000_000_000L, "6개 일치"),
	SECOND(5, 30_000_000L, "5개 일치, 보너스 볼 일치", true),
	THIRD(5, 1_500_000L, "5개 일치"),
	FOURTH(4, 50_000L, "4개 일치"),
	FIFTH(3, 5_000L, "3개 일치"),
	NONE(0, 0L, "");
	
	companion object {
		fun valueOf(matchCount: Int, matchBonus: Boolean): LottoRank {
			return when (matchCount) {
				6 -> FIRST
				5 -> if (matchBonus) SECOND else THIRD
				4 -> FOURTH
				3 -> FIFTH
				else -> NONE
			}
		}
	}
}