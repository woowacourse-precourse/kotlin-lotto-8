package lotto.view

object OutputView {
    private const val ERROR_PREFIX = "[ERROR] "

    fun printErrorMessage(message: String) = println("$ERROR_PREFIX$message")
}
