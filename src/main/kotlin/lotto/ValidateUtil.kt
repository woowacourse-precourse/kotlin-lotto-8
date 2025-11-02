package lotto

object ValidateUtil {
    fun validatePrice(price: Int) {
        require(price % 1000 == 0)
    }
}
