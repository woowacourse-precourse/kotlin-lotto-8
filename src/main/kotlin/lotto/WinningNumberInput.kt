package lotto

import camp.nextstep.edu.missionutils.Console

class WinningNumberInput(
    private val readLine: () -> String = { Console.readLine() }
) {

    fun getWinningNumbers(): List<Int> {
        while (true) {
            try {
                val input = readLine().trim()
                val numbers = input.split(",").map { it.trim().toInt() }
                require(numbers.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
                require(numbers.all { it in 1..45 }) { "[ERROR] 로또 번호는 1부터 45 사이여야 합니다." }
                require(numbers.toSet().size == 6) { "[ERROR] 로또 번호는 중복될 수 없습니다." }
                return numbers
            } catch (e: NumberFormatException) {
                println("[ERROR] 숫자만 입력할 수 있습니다.")
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }

    fun getBonusNumber(existingNumbers: List<Int>): Int {
        while (true) {
            try {
                val input = readLine().trim()
                val number = input.toInt()
                require(number in 1..45) { "[ERROR] 보너스 번호는 1부터 45 사이여야 합니다." }
                require(number !in existingNumbers) { "[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다." }
                return number
            } catch (e: NumberFormatException) {
                println("[ERROR] 숫자만 입력할 수 있습니다.")
            } catch (e: IllegalArgumentException) {
                println(e.message)
            }
        }
    }
}