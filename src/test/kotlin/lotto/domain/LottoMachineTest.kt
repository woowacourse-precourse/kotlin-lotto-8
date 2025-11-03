package lotto.domain

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoMachineTest {

    @Test
    fun `구입 금액에 해당하는 개수만큼 로또를 생성한다`() {
        val lottos = LottoMachine.generateLottos(3000)
        assertThat(lottos).hasSize(3)
    }
}
