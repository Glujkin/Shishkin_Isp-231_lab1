fun main() {
    println("Hello, world!")

    val name = "Тимофей"
    var age = 18
    val birthYear = 2008
    println("Имя: $name, Возраст: $age, Год рождения: $birthYear")
    age += 10
    println("Через 10 лет: $age")

    val count: Int = 2
    val longNumber: Long = 1000000L
    val doubleNumber: Double = 3.14
    val floatNumber: Float = 2.5f
    val isTrue: Boolean = true
    val letter: Char = 'A'
    val text: String = "Kotlin"
    println("Int: $count, Long: $longNumber, Double: $doubleNumber")
    println("Float: $floatNumber, Boolean: $isTrue, Char: $letter, String: $text")

    val game = "Dota 2"
    val year = 2005
    val message = "$game - пользовательская карта для Warcraft III, разрабатываемая с $year года"
    println(message)

    fun main() {
        println("Hello, world!")
    }

    val a: Int = 7
    val b: Double = 3.5
    val bToInt = b.toInt()
    println("a + b = ${a + bToInt}")
    println("a / b = ${a / b}")

    val unreadCount = 5
    val readCount = 100
    val total = unreadCount + readCount
    println("У вас $total всего сообщений.")

    val x = 10
    val y = 3
    println("Сумма: ${x + y}")
    println("Разность: ${x - y}")
    println("Произведение: ${x * y}")
    println("Частное: ${x / y}")
    println("Остаток: ${x % y}")

    var counter = 10
    counter += 1
    println("counter после += 1: $counter")
    counter++
    println("counter после ++: $counter")
    counter--
    println("counter после --: $counter")

    val totalSeconds = 7385
    val hours = totalSeconds / 3600
    val minutes = (totalSeconds % 3600) / 60
    val seconds = totalSeconds % 60
    println("$totalSeconds секунд = $hours:$minutes:$seconds")

    val fahrenheit = 100.0
    val celsius = (fahrenheit - 32) * 5 / 9
    println("$fahrenheit°F = ${"%.2f".format(celsius)}°C")
}