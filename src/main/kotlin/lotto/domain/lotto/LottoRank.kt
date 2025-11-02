package lotto.domain.lotto

enum class LottoRank(val text: String, val payoutRate: Long) {
    MATCH_3("3개 일치 (5,000원)", 5_000),
    MATCH_4("4개 일치 (50,000원)", 50_000),
    MATCH_5("5개 일치 (1,500,000원)", 1_500_000,),
    MATCH_5_WITH_BONUS("5개 일치, 보너스 볼 일치 (30,000,000원)", 30_000_000),
    MATCH_6("6개 일치 (2,000,000,000원)", 2_000_000_000)
}