package academy.learnprogramming

import java.util.Date

fun main() {
        val eros : Employee = Employee("Eros", "Koller", 48, Date(1976, 10, 14))
        val john : Employee = Employee("John", "Doe", 38, Date(1986, 10, 14))
        val erosToo : Employee = Employee("Eros", "Koller", 26, Date(1998, 10, 14))


    println(eros == john)
    println(eros == erosToo)
    println(eros === erosToo)
    println(eros.equals(erosToo))

}