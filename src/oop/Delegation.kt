interface Base {
    fun printMessage() {
        println("Message from Base")
    }
}

class BaseImpl : Base

class Student(private val base: Base) : Base by base {
    override fun printMessage() {
        println("Student starts")
        base.printMessage()
        println("Student ends")
    }
}

fun main() {
    val student = Student(BaseImpl())
    student.printMessage()
}
