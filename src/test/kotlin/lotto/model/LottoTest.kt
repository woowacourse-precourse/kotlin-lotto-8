package lotto.model

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class LottoTest {
	@Test
	fun `로또 번호의 개수가 6개가 넘어가면 예외가 발생한다`() {
		assertThrows<IllegalArgumentException> {
			Lotto(listOf(1, 2, 3, 4, 5, 6, 7))
		}
	}
	@Test
	fun `로또 번호의 개수가 6개 미만이면 예외가 발생한다`() {
		assertThrows<IllegalArgumentException> {
			Lotto(listOf(1, 2, 3, 4, 5))
		}
	}
	
	@Test
	fun `로또 번호에 중복된 숫자가 있으면 예외가 발생한다`() {
		assertThrows<IllegalArgumentException> {
			Lotto(listOf(1, 2, 3, 4, 5, 5))
		}
	}
	
	@Test
	fun `로또 번호가 1 미만의 숫자를 포함하면 예외가 발생한다`() {
		assertThrows<IllegalArgumentException> {
			Lotto(listOf(0, 1, 2, 3, 4, 5))
		}
	}
	
	@Test
	fun `로또 번호가 45 초과의 숫자를 포함하면 예외가 발생한다`() {
		assertThrows<IllegalArgumentException> {
			Lotto(listOf(1, 2, 3, 4, 5, 46))
		}
	}
	
	@Test
	fun `정상적인 로또 번호는 예외가 발생하지 않는다`() {
		Lotto(listOf(1, 2, 3, 4, 5, 6))
	}
	
	@Test
	fun `contains 메서드가 숫자를 정확히 확인한다`() {
		val lotto = Lotto(listOf(1, 2, 3, 4, 5, 6))
		assert(lotto.contains(1))
		assert(!lotto.contains(7))
	}
	
	@Test
	fun `getSortedNumbers가 정렬된 리스트를 반환한다`() {
		val lotto = Lotto(listOf(6, 5, 4, 3, 2, 1))
		val sortedNumbers = lotto.getSortedNumbers()
		assert(sortedNumbers == listOf(1, 2, 3, 4, 5, 6))
	}
	
}