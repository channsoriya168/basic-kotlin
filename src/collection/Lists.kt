package collection

fun main() {
    //listOf
    /**
     * when use listOf it can not add new
     */
    var numbers = listOf<Int>(10,20,30)
    println(numbers)
    /**
     * mutableListOf
     * when use mutablelistof can add
     */

    var names: MutableList<String> = mutableListOf("John","VSL")
    names.add("John")
    println(names)

}