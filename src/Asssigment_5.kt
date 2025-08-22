
class Person(val name: String, val age: Int) {

    // Secondary constructor: only name with default age = 18
    constructor(name: String) : this(name, 18)

    init {
        println("Person created: Name = $name, Age = $age")
    }
}

fun main() {
    val p1 = Person("Reyhan", 19)
    val p2 = Person("nazim")
}
