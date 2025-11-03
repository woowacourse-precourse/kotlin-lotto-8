package lotto

object ValidateUtil {
    fun validatePrice(price: Int) {
        require(price % 1000 == 0) { "지불할 가격은 1,000단위만 가능합니다." }
    }

    fun validateLottoNumber(lotto: List<Int>) {
        require(lotto.size == 6) { "[ERROR] 로또 번호는 6개여야 합니다." }
        require(lotto.distinct().size == 6) { "[ERROR] 로또 번호는 중복되어서는 안됩니다." }
        require(lotto.filter { it in 1..45 }.size == 6) { "[ERROR] 로또 번호는 1부터 45만 가능합니다." }
    }
}
