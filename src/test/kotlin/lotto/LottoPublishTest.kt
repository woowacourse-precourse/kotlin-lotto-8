package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class LottoPublishTest {
    @Test
    @DisplayName("로또 번호 포맷팅: 정렬 및 문자열 출력형태 확인")
    fun `로또 번호 포맷팅 테스트`() {
        val lotto = Lotto(listOf(43, 8, 21, 42, 23, 41))

        val formattedString = formatLottoNumbers(lotto)

        assertThat(formattedString).isEqualTo("[8, 21, 23, 41, 42, 43]")
    }

}