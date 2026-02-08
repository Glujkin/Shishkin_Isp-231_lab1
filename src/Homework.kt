fun main() {
    val favoriteGame = "The Witcher 3"
    val favoriteNumber = 7
    val pi = 3.14159
    val favoriteLetter = 'K'
    println("Игра: $favoriteGame, Цифра: $favoriteNumber, Пи: $pi, Буква: $favoriteLetter")

    val piValue = 3.14
    val radius = 5
    val area = piValue * radius * radius
    println("Площадь круга: $area")

    print("Введите имя: ")
    val userName = readln()
    print("Введите год рождения: ")
    val birthYear = readln().toInt()
    val currentYear = 2025
    val userAge = currentYear - birthYear
    println("$userName, вам $userAge лет.")

    print("Введите первое число: ")
    val num1 = readln().toDouble()
    print("Введите второе число: ")
    val num2 = readln().toDouble()
    println("$num1 + $num2 = ${num1 + num2}")
    println("$num1 - $num2 = ${num1 - num2}")
    println("$num1 * $num2 = ${num1 * num2}")

    print("Введите трехзначное число: ")
    val number = readln().toInt()
    val digit1 = number / 100
    val digit2 = (number % 100) / 10
    val digit3 = number % 10
    val sum = digit1 + digit2 + digit3
    println("Сумма цифр числа $number: $sum")

    print("Введите разделитель: ")
    val separator = readln()
    print("Введите первую строку: ")
    val str1 = readln()
    print("Введите вторую строку: ")
    val str2 = readln()
    print("Введите третью строку: ")
    val str3 = readln()
    println("Результат: $str1$separator$str2$separator$str3")

    print("Введите начальное число: ")
    val start = readln().toInt()
    println(start)
    println(start + 1)
    println(start + 2)

    print("Введите трехзначное число: ")
    val threeDigitNumber = readln().toInt()
    val reversed = (threeDigitNumber % 10 * 100) + ((threeDigitNumber / 10) % 10 * 10) + (threeDigitNumber / 100)
    println("Перевернутое число: $reversed")

    print("Введите натуральное число: ")
    val longNumber = readln().toInt()
    val hundreds = (longNumber / 100) % 10
    println("Число сотен: $hundreds")
}