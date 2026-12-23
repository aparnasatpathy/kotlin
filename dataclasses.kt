data class Person(val name: String) {
    var height: Int = 52
}

fun main() {
    val girl = Person("aparna")
    println(girl)
    println(girl.height)
}