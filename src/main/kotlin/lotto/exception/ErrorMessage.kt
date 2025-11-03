package lotto.exception

enum class ErrorMessage(val message: String) {
    INVALID_NUMBER_INPUT("[ERROR] 숫자만 입력해 주세요."),
    PRICE_MUST_BE_POSITIVE("[ERROR] 금액은 0보다 커야 합니다."),
    PRICE_MUST_BE_MULTIPLE_OF_1000_WON("[ERROR] 금액은 1,000원 단위로 입력해 주세요."),
    LOTTO_NUMBERS_MUST_BE_6("[ERROR] 숫자 개수가 올바르지 않습니다. 정확히 6개를 입력하세요"),
    LOTTO_NUMBER_MUST_BE_IN_RANGE_1_TO_45("[ERROR] 번호는 1부터 45 사이의 숫자여야 합니다."),
    DUPLICATE_NUMBERS_NOT_ALLOWED("[ERROR] 중복된 숫자는 입력할 수 없습니다."),
    BONUS_NUMBER_MUST_BE_DISTINCT_FROM_WINNING("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다."),
    TICKETS_MUST_BE_PURCHASED_FIRST("[ERROR] 먼저 로또 티켓을 구매하세요."),
    WINNING_NUMBERS_MUST_BE_SET_FIRST("[ERROR] 당첨 번호를 먼저 입력하세요."),
    UNEXPECTED_TICKET_COUNT("[ERROR] 생성된 티켓 수가 가격과 일치하지 않습니다."),
    TICKETS_ALREADY_PURCHASED("[ERROR] 이미 티켓을 구매한 상태입니다."),
    BONUS_NUMBER_ALREADY_SET("[ERROR] 보너스 번호는 한번만 입력 가능합니다."),
    DRAW_MUST_BE_COMPLETE("[ERROR] 당첨 번호와 보너스 번호를 모두 설정하세요."),
    TICKET_NUMBERS_MUST_BE_6("[ERROR] 로또 번호는 6개여야 합니다."),
    TICKET_NUMBERS_MUST_BE_UNIQUE("[ERROR] 로또 번호는 중복될 수 없습니다."),
    WINNING_NUMBERS_ALREADY_SET("[ERROR] 당첨 번호는 한번만 입력 가능합니다.")

}