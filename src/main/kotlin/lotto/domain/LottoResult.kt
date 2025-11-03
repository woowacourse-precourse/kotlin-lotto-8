package lotto.domain

class LottoResult(
    private val ranks: Map<LottoRank, Int>,
    private val lottoCount: Int
) {

    fun getCount(rank: LottoRank): Int {
        return ranks[rank] ?: 0
    }

    fun totalPrize(): Long {
        return ranks.entries.sumOf { (rank, count) -> rank.prize * count }
    }

    fun rateReturn(): Double {
        return (totalPrize().toDouble() / (lottoCount * 1000L)) * 100
    }
}