package lotto.controller

import camp.nextstep.edu.missionutils.Randoms
import lotto.model.Lotto
import lotto.model.LottoRank
import lotto.model.WinningLotto
import lotto.util.Constants.LOTTO_MAX_NUMBER
import lotto.util.Constants.LOTTO_MIN_NUMBER
import lotto.util.Constants.LOTTO_NUMBER_COUNT
import lotto.util.Constants.LOTTO_PRICE
import lotto.view.InputView
import lotto.view.OutputView


class LottoController {
	
	fun run() {
		val lottos = purchaseLottos()
		OutputView.printPurchasedLottos(lottos)
		
		val winningLotto = createWinningLotto()
		
		val statistics = calculateStatistics(lottos, winningLotto)
		val profitRate = calculateProfitRate(statistics, lottos.size * LOTTO_PRICE)
		
		OutputView.printWinningStatistics(statistics, profitRate)
	}
	
	private fun purchaseLottos(): List<Lotto> {
		val amount = retryOnException { InputView.readPurchaseAmount() }
		val count = amount / LOTTO_PRICE
		return generateLottos(count)
	}
	
	private fun generateLottos(count: Int): List<Lotto> {
		return List(count) {
			val numbers = Randoms.pickUniqueNumbersInRange(LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER, LOTTO_NUMBER_COUNT)
			Lotto(numbers)
		}
	}
	
	private fun createWinningLotto(): WinningLotto {
		val winningNumbers = retryOnException { InputView.readWinningNumbers() }
		val bonusNumber = retryOnException { InputView.readBonusNumber(winningNumbers) }
		return WinningLotto(Lotto(winningNumbers), bonusNumber)
	}
	
	private fun calculateStatistics(lottos: List<Lotto>, winningLotto: WinningLotto): Map<LottoRank, Int> {
		val statistics = mutableMapOf<LottoRank, Int>()
		LottoRank.values().forEach { statistics[it] = 0 }
		
		lottos.forEach { lotto ->
			val rank = winningLotto.calculateRank(lotto)
			statistics[rank] = statistics.getOrDefault(rank, 0) + 1
		}
		return statistics
	}
	
	private fun calculateProfitRate(statistics: Map<LottoRank, Int>, totalPurchaseAmount: Int): Double {
		val totalPrizeMoney = statistics.entries.sumOf { (rank, count) ->
			rank.prizeMoney * count
		}
		return (totalPrizeMoney.toDouble() / totalPurchaseAmount.toDouble()) * 100.0
	}

	private fun <T> retryOnException(block: () -> T): T {
		while (true) {
			try {
				return block()
			} catch (e: IllegalArgumentException) {
				OutputView.printError(e.message)
			}
		}
	}
}