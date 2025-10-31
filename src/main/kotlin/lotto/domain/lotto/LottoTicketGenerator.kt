package lotto.domain.lotto

import lotto.domain.NumbersProvider
import lotto.domain.Price
import lotto.view.LottoText

object LottoTicketGenerator {

    fun generateTickets(price: Price, numbersProvider: NumbersProvider): List<Lotto> {
        val ticketCount = price.value / LottoText.THOUSAND_WON
        val lottoList = mutableListOf<Lotto>()
        repeat(ticketCount) {
            val intArr = numbersProvider.generateNumber()
            intArr.sort()
            lottoList.add(Lotto(intArr))
        }
        return lottoList
    }
}