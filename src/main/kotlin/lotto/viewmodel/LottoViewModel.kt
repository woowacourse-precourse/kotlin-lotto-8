package lotto.viewmodel

class LottoViewModel {
    var purchaseAmount: Int = 0
        private set

    fun setPurchaseAmount(amount: Int) {
        purchaseAmount = amount
    }
}
