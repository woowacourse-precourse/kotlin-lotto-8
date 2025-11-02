package lotto

object LottoMessages {
    // 1. 입력 프롬프트
    const val PROMPT_PURCHASE_AMOUNT = "구입금액을 입력해 주세요."
    const val PROMPT_WINNING_NUMBER = "\n당첨 번호를 입력해 주세요."
    const val PROMPT_BONUS_NUMBER = "\n보너스 번호를 입력해 주세요."

    // 2. 구매 결과
    const val PURCHASE_COUNT_FORMAT = "\n%d개를 구매했습니다."

    // 3. 로또 번호 포맷
    const val LOTTO_PREFIX = "["
    const val LOTTO_SEPARATOR = ", "
    const val LOTTO_POSTFIX = "]"

    // 4. 통계 헤더
    const val STATISTICS_HEADER = "\n당첨 통계\n---"

    // 5. 통계 내용
    const val PROFIT_RATE_FORMAT = "총 수익률은 %.1f%%입니다."
    const val RANK_SECOND_MATCH = "5개 일치, 보너스 볼 일치"
    const val RANK_DEFAULT_MATCH_FORMAT = "%d개 일치"
    const val RANK_OUTPUT_FORMAT = "%s (%s원) - %d개"
}