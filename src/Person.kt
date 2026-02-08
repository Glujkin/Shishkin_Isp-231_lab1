fun main() {
    print("Введите ваше имя: ")
    val name = readln()

    print("Введите ваш возраст: ")
    val age = readln().toInt()

    println("Привет, $name! Тебе $age лет.")
    println("Через 5 лет тебе будет ${age + 5} лет.")
}