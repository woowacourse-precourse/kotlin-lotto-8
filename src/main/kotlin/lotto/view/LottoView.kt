package lotto.view

import camp.nextstep.edu.missionutils.Console.readLine
import lotto.domain.Lotto
import lotto.domain.LottoRank
import lotto.domain.LottoResult

class LottoView {

    fun getLottoInput(): String {
        return readLine().trim()
    }

    fun printGuidanceMessage(guidanceMessage: GuidanceMessage) {
        println(guidanceMessage.message)
    }

    fun printMyLottoNumbers(lottoNumbers: List<Lotto>) {
        println("${lottoNumbers.size}개를 구매했습니다.")
        lottoNumbers.forEach { println(it.toString()) }
    }

    fun printMyWinningLotto(lottoResult: LottoResult) {
        printGuidanceMessage(GuidanceMessage.Statistic)
        LottoRank.entries.forEach {
            if (it == LottoRank.DEFAULT) {
                return@forEach
            }
            val count = lottoResult.getCount(it)
            println(it.description(count))
        }
    }

    fun printMyRateReturn(lottoResult: LottoResult) {
        val rate = lottoResult.rateReturn()
        println("총 수익률은 ${String.format("%.1f", rate)}%입니다.")
    }
}