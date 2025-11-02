package lotto.util

import lotto.domain.Lotto

interface LottoGenerator {
    fun generate(count: Int): List<Lotto>
    fun generateOne(): List<Int>
}