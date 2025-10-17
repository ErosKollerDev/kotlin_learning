package academy.learnprogramming

import java.util.Date

fun main() {
    val something: Employee = Employee("Eros", "Koller", 48, Date(1976, 10, 14))
    println(something)

    val change = 4.22
    println("To show the value fo change, your change is $$change")


    val numerator = 10.99
    val denominator = 20.00
    println("The value of numerator  $numerator divided by $denominator is ${numerator / denominator} ")

    println("The employee's name is ${something.name}")


    val filePath = """/home/eros/Documents/SeiLah/Dude  """
    val breakingLinesWithString = """
        *$filePath
        *hi
        *Dude
        *Hey
        *How's going man
        *Cool, And You
        *Fine, man
        *Total
    """.trimMargin("*")
    println(breakingLinesWithString)
}