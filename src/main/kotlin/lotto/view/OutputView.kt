package lotto.view

import lotto.util.ERROR_PREFIX

object OutputView {
    fun printErrorMessage(message: String) = println("$ERROR_PREFIX$message")
}
