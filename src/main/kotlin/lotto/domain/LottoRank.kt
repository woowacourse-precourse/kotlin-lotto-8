package lotto.domain

import java.text.DecimalFormat

enum class LottoRank(
    val matchCount: Int,
    val prize: Long,
    val bonus: Boolean = false
) {
    DEFAULT(0, 0),
    FIFTH(3, 5_000),
    FOURTH(4, 50_000),
    THIRD(5, 1_500_000),
    SECOND(5, 30_000_000, true),
    FIRST(6, 2_000_000_000);

    companion object {
        fun of(match: Int, matchBonus: Boolean): LottoRank {
            return when (match) {
                6 -> FIRST
                5 if matchBonus -> SECOND
                5 -> THIRD
                4 -> FOURTH
                3 -> FIFTH
                else -> DEFAULT
            }
        }
    }

    fun description(count: Int): String {
        val formatter = DecimalFormat("#,###")
        return "${matchCount}개 일치${if (bonus) ", 보너스 볼 일치" else ""} (${formatter.format(prize)}원) - ${count}개"
    }
}