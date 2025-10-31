package lotto.domain

interface NumbersProvider {

    fun generateNumber(): MutableList<Int>
}