package lotto.model

class WinningLotto(
    private val winningNumber: List<Int>,
    private val bonusNumber: Int
) {
    fun match(lottos: List<Lotto>): Map<LottoRank, Int> {
        return lottos.mapNotNull { lotto ->
            val numbers = lotto.getNumbers()
            val matchCount = numbers.count { it in winningNumber }
            val matchBonus = numbers.contains(bonusNumber)
            LottoRank.of(matchCount, matchBonus)
        }.groupingBy { it }.eachCount()
    }
}