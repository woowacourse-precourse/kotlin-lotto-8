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
    LottoConfig.createController().run()
}

object LottoConfig {
    fun createController(): LottoController {
        val inputPort = InputView
        val outputPort = OutputView
        val parser = Parser()
        val validator = InputValidator(parser)
        val lottoGenerator = LottoNumberGenerator()

        val inputService = InputService(inputPort, validator, parser)
        val lottoService = LottoService(lottoGenerator)

        return LottoController(inputService, lottoService, outputPort)
    }
}


