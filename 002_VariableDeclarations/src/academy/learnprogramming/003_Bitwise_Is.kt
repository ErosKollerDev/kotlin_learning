package academy.learnprogramming

import java.util.Date

fun main() {

    val x = 0x1001;
    val y = 0x10;
    println(x)
    println(y)

    println(x or y)
    println(x and y)

    val something : Any = Employee("Eros", "Koller", 48, Date(1976,10, 14))
    if(something is Employee){
        println("Hehhhhhhh")
        //smart casting
        println(something.surname)
    }

}