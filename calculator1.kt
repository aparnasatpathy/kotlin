fun calculate(num1: Int, num2: Int, operator: Char): Int {
    return when (operator) {
        '+' -> num1 + num2
        '-' -> num1 - num2
        '*' -> num1 * num2
        '/' -> num1 / num2
        else -> 0
    }
}

fun main() {
    println(calculate(12, 5, '+'))
    println(calculate(10, 5, '-'))
    println(calculate(10, 5, '*'))
    println(calculate(10, 5, '/'))
}