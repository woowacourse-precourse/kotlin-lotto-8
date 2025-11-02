package lotto

const val ERROR_MESSAGE: String = "[ERROR]"
const val ERROR_WRONG_PRICE = "잘못된 가격입니다. 다시 입력해주세요."
const val ERROR_WRONG_LOTTO_NUMBER = "잘못된 로또 번호입니다. 다시 입력해주세요."
const val ERROR_WRONG_BONUS_NUMBER = "잘못된 보너스 번호입니다. 다시 입력해주세요."

internal fun Error.print() = when (this) {
    Error.WRONG_PRICE -> println("$ERROR_MESSAGE $ERROR_WRONG_PRICE")
    Error.WRONG_LOTTO_NUMBER -> println("$ERROR_MESSAGE $ERROR_WRONG_LOTTO_NUMBER")
    Error.WRONG_BONUS_NUMBER -> println("$ERROR_MESSAGE $ERROR_WRONG_BONUS_NUMBER")
}
