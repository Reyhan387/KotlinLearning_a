open class BankAccount(
    public val accountHolderName: String,   // public
    internal val bankName: String           // internal
) {
    private var balance: Double = 0.0       // private

    protected fun showBalance() {           // protected function
        println("Balance for $accountHolderName at $bankName is: $balance")
    }

    fun deposit(amount: Double) {
        if (amount > 0) {
            balance += amount
        }
    }
}

class SavingsAccount(accountHolderName: String, bankName: String) :
    BankAccount(accountHolderName, bankName) {

    fun displayBalance() {
        // Access protected function
        showBalance()
    }
}

fun main() {
    val savings = SavingsAccount("Reyhan", "SBI Bank")
    savings.deposit(5000.0)
    savings.displayBalance()
}
