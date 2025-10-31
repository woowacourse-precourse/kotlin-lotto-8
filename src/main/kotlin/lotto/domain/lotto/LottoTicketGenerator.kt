package lotto.domain.lotto

import lotto.domain.Price
import lotto.domain.RandomNumberProvider
import lotto.view.LottoText

object LottoTicketGenerator {

    fun generateTickets(price: Price): List<Lotto> {
        val ticketCount = price.value / LottoText.THOUSAND_WON
        val lottoList = mutableListOf<Lotto>()
        repeat(ticketCount) {
            val intArr = RandomNumberProvider.generateNumber()
            intArr.sort()
            lottoList.add(Lotto(intArr))
        }
        return lottoList
    }
}