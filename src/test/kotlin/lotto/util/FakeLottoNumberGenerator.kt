package lotto.util

import lotto.domain.Lotto

class FakeLottoNumberGenerator(
    private val fakeNumbers: List<List<Int>>
) : LottoGenerator {

    override fun generate(count: Int): List<Lotto> {
        return fakeNumbers.take(count).map { Lotto.from(it) }
    }

    override fun generateOne(): List<Int> {
        return fakeNumbers.firstOrNull() ?: emptyList()
    }
}

