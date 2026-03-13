package api

interface PaymentApi {
    fun process(amount: Long): Boolean
}
