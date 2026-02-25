package oop

class  Account(
    var id : Int,
    val balance: Long
){
    init {
        if(balance >= 0){
            println("Balance: $balance")
        }
    }
}
//Encapsulation
//this only primary constructor not param
class Account1(balance: Long){
    //this private property
    private var _balance = balance
    //get balance
    fun getBalance() = _balance
    fun deposit(amount: Long){
//        require id condition before executing important logic.
        require(amount > 0)
            _balance += amount
    }
    fun withdraw(amount: Long){
        require(amount > 0 && amount <= _balance)
            _balance -= amount
    }
}


//inherit
open class Account2(){
    open fun calculateFee(): Long = 0
}
class PremiumAccount : Account2(){
    override fun calculateFee(): Long = 0
}
class NormalAccount : Account2(){
    override fun calculateFee(): Long = 100
    fun printFee(){
        println(calculateFee())
    }
}
fun main() {
//account
    Account(id = 1,balance = 1500)
    Account(id = 2,balance = 0)

    //account 1
   val account=  Account1(balance = 1500)
    //deposit balance
    account.deposit(1500)
    //withdraw balance
    account.withdraw(100)
    println(account.getBalance())


    //account 2 about inherit
    val normalAccount = NormalAccount()
    normalAccount.printFee()
}