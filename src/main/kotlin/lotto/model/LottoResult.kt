package lotto.model


class LottoResult(private val ranks: List<Rank>) {

    /**
     * 특정 등수의 당첨 개수를 반환
     */
    fun getWinningCount(rank: Rank): Int {
        return ranks.count { it == rank }
    }

    fun calculateProfit(): Int {
        return ranks.sumOf { it.prize }
    }

    fun calculateProfitRate(purchaseAmount: Int): Double {
        require(purchaseAmount > 0) { ERROR_INVALID_PURCHASE_AMOUNT }
        return calculateProfit().toDouble() / purchaseAmount * 100
    }

    companion object {
        private const val ERROR_INVALID_PURCHASE_AMOUNT = "[ERROR] 구입 금액은 0보다 커야 합니다."
    }
}
