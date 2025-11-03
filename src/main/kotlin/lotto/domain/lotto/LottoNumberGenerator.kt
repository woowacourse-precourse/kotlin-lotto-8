package lotto.domain.lotto

import lotto.domain.NumbersProvider
import lotto.domain.Price
import lotto.view.LottoText

class LottoNumberGenerator(private val numbersProvider: NumbersProvider) {

    fun generateTickets(price: Price): List<List<Int>> {
        val ticketCount = price.value / LottoText.THOUSAND_WON
        val lottoNumberList = mutableListOf<MutableList<Int>>()
        repeat(ticketCount) {
            val intArr = numbersProvider.generateNumber()
            intArr.sort()
            lottoNumberList.add(intArr)
        }
        return lottoNumberList
    }
}