package lotto.domain.validator

object BonusNumberValidator {
    private const val LOTTO_NUMBER_MIN = 1
    private const val LOTTO_NUMBER_MAX = 45

    fun validate(input: String, winningNumbers: List<Int>): Int {
        val bonusNumber = input.toIntOrNull()
            ?: throw IllegalArgumentException("보너스 번호는 숫자여야 합니다.")

        require(bonusNumber in LOTTO_NUMBER_MIN..LOTTO_NUMBER_MAX) { "보너스 번호는 ${LOTTO_NUMBER_MIN}부터 ${LOTTO_NUMBER_MAX} 사이의 숫자여야 합니다." }
        require(bonusNumber !in winningNumbers) { "보너스 번호는 당첨 번호와 중복될 수 없습니다." }

        return bonusNumber
    }
}
