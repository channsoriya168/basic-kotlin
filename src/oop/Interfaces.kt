package oop
interface Named{
    val name: String
}
interface Student: Named {
    val firstName: String
    val lastName: String
    override val name: String
        get() = "$firstName $lastName"
}

data class Grade(override val firstName: String, override val lastName: String,val grade: Int) : Student
fun main() {
  val grade = Grade(firstName = "Chann", lastName = "Soriya",1)
    println(grade.name)
}