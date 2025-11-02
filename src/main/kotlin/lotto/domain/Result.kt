package lotto.domain

import lotto.constant.LottoConstants.LOTTO_PRICE

class Result(private val rankCounts: Map<Rank, Int>) {

    fun countOf(rank: Rank): Int = rankCounts[rank] ?:0

    fun yield(): Double {
        val totalPrize = rankCounts.entries.sumOf { (rank, count) -> rank.price * count }
        val totalCost = rankCounts.values.sum() * LOTTO_PRICE
        return (totalPrize.toDouble() / totalCost) * 100
    }
}