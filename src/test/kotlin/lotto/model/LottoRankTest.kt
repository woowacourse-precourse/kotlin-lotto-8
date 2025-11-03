package lotto.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class LottoRankTest {
	
	@Test
	fun `6개 일치 시 1등을 반환한다`() {
		assertThat(LottoRank.valueOf(6, false)).isEqualTo(LottoRank.FIRST)
		assertThat(LottoRank.valueOf(6, true)).isEqualTo(LottoRank.FIRST)
	}
	
	@Test
	fun `5개 일치 및 보너스 볼 일치 시 2등을 반환한다`() {
		assertThat(LottoRank.valueOf(5, true)).isEqualTo(LottoRank.SECOND)
	}
	
	@Test
	fun `5개 일치 및 보너스 볼 불일치 시 3등을 반환한다`() {
		assertThat(LottoRank.valueOf(5, false)).isEqualTo(LottoRank.THIRD)
	}
	
	@Test
	fun `4개 일치 시 4등을 반환한다`() {
		assertThat(LottoRank.valueOf(4, false)).isEqualTo(LottoRank.FOURTH)
		assertThat(LottoRank.valueOf(4, true)).isEqualTo(LottoRank.FOURTH)
	}
	
	@Test
	fun `3개 일치 시 5등을 반환한다`() {
		assertThat(LottoRank.valueOf(3, false)).isEqualTo(LottoRank.FIFTH)
		assertThat(LottoRank.valueOf(3, true)).isEqualTo(LottoRank.FIFTH)
	}
	
	@Test
	fun `2개 이하 일치 시 NONE을 반환한다`() {
		assertThat(LottoRank.valueOf(2, false)).isEqualTo(LottoRank.NONE)
		assertThat(LottoRank.valueOf(1, true)).isEqualTo(LottoRank.NONE)
		assertThat(LottoRank.valueOf(0, false)).isEqualTo(LottoRank.NONE)
	}
}