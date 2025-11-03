package lotto.utils

interface NumbersProvider {

    fun generateNumber(): MutableList<Int>
}