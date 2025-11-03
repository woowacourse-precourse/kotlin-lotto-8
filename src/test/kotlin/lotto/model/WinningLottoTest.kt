package lotto.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class WinningLottoTest {
	
	private lateinit var winningLotto: WinningLotto
	
	@BeforeEach
	fun setUp() {
		val winningNumbers = Lotto(listOf(1, 2, 3, 4, 5, 6))
		val bonusNumber = 7
		winningLotto = WinningLotto(winningNumbers, bonusNumber)
	}
	
	@Test
	fun `1등 테스트 - 6개 번호 일치`() {
		val userLotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
		assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(LottoRank.FIRST)
	}
	
	@Test
	fun `2등 테스트 - 5개 번호 및 보너스 번호 일치`() {
		val userLotto = Lotto(listOf(1, 2, 3, 4, 5, 7))
		assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(LottoRank.SECOND)
	}
	
	@Test
	fun `3등 테스트 - 5개 번호 일치, 보너스 번호 불일치`() {
		val userLotto = Lotto(listOf(1, 2, 3, 4, 5, 8))
		assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(LottoRank.THIRD)
	}
	
	@Test
	fun `4등 테스트 - 4개 번호 일치`() {
		val userLotto = Lotto(listOf(1, 2, 3, 4, 8, 9))
		assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(LottoRank.FOURTH)
	}
	
	@Test
	fun `5등 테스트 - 3개 번호 일치`() {
		val userLotto = Lotto(listOf(1, 2, 3, 8, 9, 10))
		assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(LottoRank.FIFTH)
	}
	
	@Test
	fun `꽝 테스트 - 2개 번호 일치`() {
		val userLotto = Lotto(listOf(1, 2, 8, 9, 10, 11))
		assertThat(winningLotto.calculateRank(userLotto)).isEqualTo(LottoRank.NONE)
	}
}