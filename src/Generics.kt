//simple function
fun PrintInt(value: Int){println(value)}
fun PrintString(value: String){println(value)}

/**
 * when simple function it specific if paramter int and sting or others
 *
 * this generics
 */
fun <T> printValue(value: T) {
    println(value)
}
//generic class
class Box<T>(var value: T)

fun main() {
    PrintInt(5)
    PrintString("VSL")
    /**
     *  this function generic
     */
    printValue("VSL")
    printValue(1)
    //this generic clss
    val box = Box(1)
    val boo2 =Box("Rith bek")
    /**
     * Generic List
     */
    val numbers: List<Int> = listOf(1, 2, 3)
    val names: List<String> = listOf("A", "B")
    for (item in numbers) {
        println(item)
    }


}