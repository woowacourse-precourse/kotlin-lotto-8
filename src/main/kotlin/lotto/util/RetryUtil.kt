package lotto.util

import java.lang.IllegalArgumentException

object RetryUtil {

    fun <T> retrySuccess(block: () -> T): T {
        while (true) {
            try {
                return block()
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}