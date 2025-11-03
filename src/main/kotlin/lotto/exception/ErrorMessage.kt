package lotto.exception

enum class ErrorMessage(val message: String) {
    INVALID_NUMBER_INPUT("[ERROR] 숫자만 입력해 주세요."),
    PRICE_MUST_BE_POSITIVE("[ERROR] 금액은 0보다 커야 합니다."),
    PRICE_MUST_BE_MULTIPLE_OF_1000_WON("[ERROR] 금액은 1,000원 단위로 입력해 주세요."),
    LOTTO_NUMBERS_MUST_BE_6("[ERROR] 숫자 개수가 올바르지 않습니다. 정확히 6개를 입력하세요"),
    LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45("[ERROR] 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_NUMBERS_NOT_ALLOWED("[ERROR] 중복된 숫자는 입력할 수 없습니다."),
    BONUS_NUMBER_MUST_BE_DISTINCT_FROM_WINNING("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.")
}