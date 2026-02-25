package oop


// Class with primary constructor, but without a body
class Person(var name: String, var age: Int)
//class
class  Person1(){
    var name =""
    var age =0

}

//
class User(val name: String, var age: Int) {
    init {
        require(age == 0) { "Age cannot be negative" }
    }

    fun introduce() {
        println("Hi, I'm $name and I'm $age years old")
    }
}

class Order(var price: Double) {
    var totalPrice = 0.0
   // First initializer block
    init {
       // Runs first when an instance is created
        println("Calculating tax")
    }
//    second initializer block
    init {
    // Second initializer block
        totalPrice = price*1.1;
    }
}

fun main() {
    val person = Person(name = "chann soriya", age = 18)
    println("name = ${person.name}, age = ${person.age}")
    val person1 = Person1()
    person1.name = "Person 1"
    println(person1.name)



//    user
//    val user = User("chann soriya", age = 18)
//    println("name = ${user.name}, age = ${user.age}")
//    println(user.introduce())
//    use age 0
//    val user1 = User("chann soriya", age = 0)
//    println("name = ${user1.name}, age = ${user1.age}")


   val order = Order(price=0.5)
    println(order.totalPrice)
}