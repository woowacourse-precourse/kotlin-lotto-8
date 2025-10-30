package lotto.exception

enum class ErrorMessage(val message: String) {
    INVALID_PRICE_INPUT("[ERROR] 금액은 숫자만 입력해 주세요."),
    PRICE_MUST_BE_POSITIVE("[ERROR] 금액은 0보다 커야 합니다."),
    PRICE_MUST_BE_MULTIPLE_OF_1000_WON("[ERROR] 금액은 1,000원 단위로 입력해 주세요."),

}