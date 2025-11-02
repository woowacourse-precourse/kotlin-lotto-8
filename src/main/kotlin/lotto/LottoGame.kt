package lotto

class LottoGame(
    val lottos: List<Lotto>,
    val winNumbers: Lotto,
    val bonusNumber: Int
) {
    val rankCount: Map<LottoRank, Int> by lazy { calculate() }

    private fun calculate(): Map<LottoRank, Int> {
        val tempRankCount = mutableMapOf<LottoRank, Int>()

        lottos.forEach {
            val rank = RankDecider.decide(it, winNumbers, bonusNumber)
            if (rank != LottoRank.NOTHING) tempRankCount[rank] =
                tempRankCount.getOrDefault(rank, 0) + 1
        }

        return tempRankCount
    }
}