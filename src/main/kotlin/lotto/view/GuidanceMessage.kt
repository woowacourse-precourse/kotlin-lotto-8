package lotto.view

enum class GuidanceMessage(
    val message: String
) {
    LottoAmount("구입금액을 입력해 주세요."),
    WinningLottoNumbers("당첨 번호를 입력해 주세요."),
    BonusLottoNumber("보너스 번호를 입력해 주세요."),
    Statistic("당첨 통계\n---")
}