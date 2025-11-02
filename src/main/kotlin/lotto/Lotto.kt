package lotto

import camp.nextstep.edu.missionutils.Randoms
import java.text.DecimalFormat

class Lotto(private val numbers: List<Int>) {
    init {
        require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
        require(numbers.distinct().size == 6) { "[ERROR] 로또 번호는 중복되어서는 안됩니다." }
    }

    fun printResult(lottos: List<List<Int>>, bonus: Int, price: Int) {
        val bonusMatch = getBonus() == bonus

        val count3 = getEqualsCount(lottos, 3)
        val count4 = getEqualsCount(lottos, 4)
        val count5 = if (!bonusMatch) getEqualsCount(lottos, 5) else 0
        val count6 = getEqualsCount(lottos, 6)
        val count5WithBonus = if (bonusMatch) getEqualsCount(lottos, 5) else 0

        val revenue = getRevenue(count3, count4, count5, count6, count5WithBonus)
        val roi = calculateROI(revenue, price)

        println("당첨 통계")
        println("---")
        println("3개 일치 (5,000원) - ${count3}개")
        println("4개 일치 (50,000원) - ${count4}개")
        println("5개 일치 (1,500,000원) - ${count5}개")
        println("5개 일치, 보너스 볼 일치 (30,000,000원) - ${count5WithBonus}개")
        println("6개 일치 (2,000,000,000원) - ${count6}개")
        println("총 수익률은 ${roi}%입니다.")
    }

    private fun getBonus() = Randoms.pickNumberInRange(1, 45)

    private fun getEqualsCount(lottos: List<List<Int>>, count: Int) =
        lottos.count { it.intersect(numbers.toSet()).count() == count }

    private fun getRevenue(count3: Int, count4: Int, count5: Int, count6: Int, count5WithBonus: Int) =
        count3 * 5000 + count4 * 50000 + count5 * 1500000 + count6 * 2000000000 + count5WithBonus * 30000000

    private fun calculateROI(revenue: Int, price: Int) = DecimalFormat("#.##").format(revenue / price.toDouble() * 100)
}
