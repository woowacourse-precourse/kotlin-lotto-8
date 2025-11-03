package lotto.util

import lotto.model.Lotto

interface LottoGenerator {
    fun generate(count: Int): List<Lotto>
    fun generateOne(): List<Int>
}