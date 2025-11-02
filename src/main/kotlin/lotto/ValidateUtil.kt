package lotto

object ValidateUtil {
    fun validatePrice(price: Int) {
        require(price % 1000 == 0)
    }

    fun validateLottoNumber(lotto: List<Int>) {
        require(lotto.size == 6)
        require(lotto.distinct().size == 6)
        require(lotto.filter { it in 1..45 }.size == 6)
    }
}
