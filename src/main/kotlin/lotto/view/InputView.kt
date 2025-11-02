package lotto.view

import camp.nextstep.edu.missionutils.Console

object InputView {

    fun inputBuyPrice(): String {
        println("구입금액을 입력해 주세요.")
        return Console.readLine()
    }

    fun inputLottoNumbers(): String {
        println("당첨 번호를 입력해 주세요.")
        return Console.readLine()
    }

    fun inputBonusNumber(): String {
        println("보너스 번호를 입력해 주세요.")
        return Console.readLine()
    }
}