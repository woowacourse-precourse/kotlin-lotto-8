package lotto.util

import lotto.util.Constants.LOTTO_NUMBER_COUNT
import lotto.util.Constants.LOTTO_PRICE
import lotto.util.Constants.MAX_LOTTO_NUMBER
import lotto.util.Constants.MIN_LOTTO_NUMBER

object ErrorMessages {
    const val UNKNOWN_ERROR = "Unknown error"

    const val ERROR_NOT_A_NUMBER = "숫자를 입력해야 합니다."
    const val ERROR_IS_BLANK = "값이 입력되지 않았습니다."

    const val ERROR_PURCHASE_NOT_A_NUMBER = "구입 금액은 숫자여야 합니다."
    const val ERROR_PURCHASE_MINIMUM = "구입 금액은 ${LOTTO_PRICE}원 이상이어야 합니다."
    const val ERROR_PURCHASE_UNIT = "구입 금액은 ${LOTTO_PRICE}원 단위여야 합니다."

    const val ERROR_WINNING_COUNT = "당첨 번호는 ${LOTTO_NUMBER_COUNT}개여야 합니다."
    const val ERROR_WINNING_RANGE = "로또 번호는 ${MIN_LOTTO_NUMBER}부터 $MAX_LOTTO_NUMBER 사이의 숫자여야 합니다."
    const val ERROR_WINNING_DUPLICATE = "당첨 번호는 중복될 수 없습니다."

    const val ERROR_BONUS_RANGE = "보너스 번호는 ${MIN_LOTTO_NUMBER}부터 $MAX_LOTTO_NUMBER 사이의 숫자여야 합니다."
    const val ERROR_BONUS_DUPLICATE_WINNING = "보너스 번호는 당첨 번호와 중복될 수 없습니다."

    const val ERROR_INVALID_NUMBER_COUNT = "로또 번호는 6개여야 합니다."
    const val ERROR_DUPLICATE_NUMBERS = "로또 번호는 중복될 수 없습니다."
    const val ERROR_INVALID_NUMBER_RANGE = "로또 번호는 1부터 45 사이의 숫자여야 합니다."

    const val ERROR_MATCH_COUNT = "일치 개수가 범위를 벗어났습니다."
}
