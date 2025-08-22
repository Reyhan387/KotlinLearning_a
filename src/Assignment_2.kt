fun evaluateScore2 (score: Int): String {
    return if (score > 90) {
        "Excellent"
    } else if (score in 75..90) {
        "Good"
    } else if (score in 50..74) {
        "Pass"
    } else {
        "Fail"
    }
}

fun main() {
    print("Enter exam score: ")
    val score = readLine()?.toIntOrNull()

    if (score != null) {
        val result = evaluateScore2 (score)
        println("Result: $result")
    } else {
        println("Invalid input.")
    }
}
