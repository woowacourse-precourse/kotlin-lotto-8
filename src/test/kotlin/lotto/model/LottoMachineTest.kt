package lotto.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class LottoMachineTest {
    @Test
    @DisplayName("로또 기계는 구매 금액만큼 정확한 개수의 로또를 발급한다")
    fun `로또 발급 개수 테스트`() {
        val lottos = LottoMachine.purchase(8000)
        assertThat(lottos).hasSize(8)
    }

    @Test
    @DisplayName("로또 기계는 1개의 로또를 발급한다")
    fun `로또 1개 발급 테스트`() {
        val lottos = LottoMachine.purchase(1000)
        assertThat(lottos).hasSize(1)
    }
}
