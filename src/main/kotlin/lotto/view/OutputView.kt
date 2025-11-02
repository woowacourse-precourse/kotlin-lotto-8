package lotto.view

import lotto.view.UiText.PROMPT_BONUS_NUMBER
import lotto.view.UiText.PROMPT_PURCHASE_AMOUNT
import lotto.view.UiText.PROMPT_WINNING_NUMBERS

object OutputView {
    fun printPurchaseAmountPrompt() {
        println(PROMPT_PURCHASE_AMOUNT)
    }

    fun printProductAmountPrompt(lottoNumbers: List<List<Int>>) {
        println()
        println("${lottoNumbers.size}개를 구매했습니다.")
        lottoNumbers.forEach { it ->
            println(it)
        }
    }

    fun printWinningNumbers() {
        println()
        println(PROMPT_WINNING_NUMBERS)
    }

    fun printBonusNumber() {
        println()
        println(PROMPT_BONUS_NUMBER)
    }
}