package lotto

import lotto.controller.LottoController
import lotto.service.InputService
import lotto.service.LottoService
import lotto.util.LottoNumberGenerator
import lotto.validator.InputValidator
import lotto.util.Parser
import lotto.view.InputView
import lotto.view.OutputView

fun main() {
    val inputPort = InputView
    val outputPort = OutputView
    val validator = InputValidator()
    val parser = Parser()
    val lottoGenerator = LottoNumberGenerator()

    val inputService = InputService(inputPort, validator, parser)
    val lottoService = LottoService(lottoGenerator)

    val controller = LottoController(inputService, lottoService, outputPort)

    controller.run()
}



