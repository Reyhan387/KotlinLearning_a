class Person6(val name: String, val age: Int) {

    init {
        println("Welcome, $name!")
    }

    fun displayInfo() {
        println("Person6 -> Name: $name, Age: $age")
    }
}

fun main() {
    val person = Person6("Reyhan", 22)
    person.displayInfo()
}
