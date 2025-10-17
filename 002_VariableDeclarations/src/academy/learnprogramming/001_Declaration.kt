package academy.learnprogramming

import java.util.Date

typealias EmployeeSet = Set<Employee>

class Employee(var name: String, var surname: String, var age: Int, var birthDate: Date) {
    override fun equals(obj: Any?): Boolean {
        if (obj is Employee) return name == obj.name && surname == obj.surname;
        return false;
    }

    override fun toString(): String {
        return "Employee(name=$name, surname=$surname, age=$age, birthDate=$birthDate)"
    }


}

fun main() {
    var uf: Char = 'c';
    val number: Int
    val smallNumber: Short = 10;
    val name: String = "Eros";
    uf = 's';

    val employeeOne = Employee("Eros", "Koller", 48, Date(1976, 10, 14))
//    println(employeeOne.name);
    val sb = StringBuilder();

    var setE: EmployeeSet = mutableSetOf(employeeOne);
    setE.forEach { println(it.name) }


    val names = arrayListOf<String>("John", "Eros", "Smith", "Bruce", "Paul")
    names.add("Phill")
    for (n in names) {
        println("name: ${n}")
    }

}


