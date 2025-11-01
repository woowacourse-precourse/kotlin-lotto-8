package lotto

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class LottoMachineTest {
    private val lottoMachine = LottoMachine()

    @Test
    fun `구입 금액만큼 로또를 발행한다`() {
        val lottos = lottoMachine.purchaseLottos(5000)

        assertThat(lottos).hasSize(5)
    }

    @Test
    fun `발행한 로또는 6개의 번호를 가진다`() {
        val lottos = lottoMachine.purchaseLottos(1000)

        assertThat(lottos[0].getNumbers()).hasSize(6)
    }

    @Test
    fun `구입 금액이 1000원 단위가 아니면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            lottoMachine.purchaseLottos(1500)
        }
    }

    @Test
    fun `구입 금액이 0원이면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            lottoMachine.purchaseLottos(0)
        }
    }

    @Test
    fun `구입 금액이 음수면 예외가 발생한다`() {
        assertThrows<IllegalArgumentException> {
            lottoMachine.purchaseLottos(-1000)
        }
    }
}
