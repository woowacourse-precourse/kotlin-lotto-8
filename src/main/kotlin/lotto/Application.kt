package lotto

import lotto.controller.LottoController
import lotto.service.LottoService
import lotto.view.LottoView

fun main() {
    // TODO: 프로그램 구현
    val lottoService = LottoService()
    val lottoView = LottoView()

    val lottoController = LottoController(lottoView, lottoService)

    lottoController.run()
}
