package lotto

import camp.nextstep.edu.missionutils.Console

object InputUtil {
    fun readPrice(): Int = Console.readLine().toInt()

    fun readLotto(): List<Int> = Console.readLine().split(",").map { it.toInt() }

    fun readBonus() = Console.readLine().toInt()
}
