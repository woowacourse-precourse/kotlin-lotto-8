package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class LottoGenerateTest {
    @Test
    @DisplayName("구입금액 8000원에 대해 8개의 로또를 발행한다.")
    fun `8000원으로 8개 로또 발행`() {
        val purchaseAmount = 8000

        val lottos = generateLottos(purchaseAmount)

        assertThat(lottos).hasSize(8)
    }

    @Test
    @DisplayName("구입금액 1000원에 대해 1개의 로또를 발행한다.")
    fun `1000원으로 1개 로또 발행`() {
        val purchaseAmount = 1000

        val lottos = generateLottos(purchaseAmount)

        assertThat(lottos).hasSize(1)
    }

}