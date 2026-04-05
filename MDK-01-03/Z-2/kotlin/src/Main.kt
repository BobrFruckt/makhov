import kotlin.random.Random

// 1. Валидация пароля
fun isValidPassword(password: String): Boolean {
    if (password.length < 8) return false
    var hasDigit = false
    var hasUpper = false
    var hasSpecial = false
    val specialChars = "!@#$%^&*()_+-=[]{}|;:,.<>?/~`"
    for (ch in password) {
        when {
            ch.isDigit() -> hasDigit = true
            ch.isUpperCase() -> hasUpper = true
            ch in specialChars -> hasSpecial = true
        }
    }
    return hasDigit && hasUpper && hasSpecial
}

// 2. Форматирование номера телефона
fun formatPhoneNumber(raw: String): String {
    // Удаляем все нецифровые символы
    val digits = raw.filter { it.isDigit() }
    // Предполагаем, что номер в формате 89123456789 (11 цифр, начинается с 8)
    return if (digits.length == 11 && digits.first() == '8') {
        "+7 (${digits.substring(1, 4)}) ${digits.substring(4, 7)}-${digits.substring(7, 9)}-${digits.substring(9)}"
    } else {
        "Неверный формат номера"
    }
}

// 3. Фильтрация списка по условию (чётные элементы)
fun filterEvenNumbers(numbers: List<Int>): List<Int> {
    return numbers.filter { it % 2 == 0 }
}

// 4. Сумма цифр числа
fun sumOfDigits(number: Int): Int {
    var n = kotlin.math.abs(number)
    var sum = 0
    while (n > 0) {
        sum += n % 10
        n /= 10
    }
    return sum
}

// 5. Генератор случайного пароля
fun generateRandomPassword(length: Int): String {
    val lower = "abcdefghijklmnopqrstuvwxyz"
    val upper = lower.uppercase()
    val digits = "0123456789"
    val special = "!@#$%^&*()_+"
    val allChars = lower + upper + digits + special
    return (1..length).map { allChars[Random.nextInt(allChars.length)] }.joinToString("")
}

// 6. Поиск дубликатов в списке
fun <T> findDuplicates(list: List<T>): List<T> {
    val counts = mutableMapOf<T, Int>()
    for (item in list) {
        counts[item] = counts.getOrDefault(item, 0) + 1
    }
    return counts.filter { it.value > 1 }.keys.toList()
}

// 7. Разворот строки
fun reverseString(s: String): String {
    return s.reversed()
}

// 8. Проверка на простое число
fun isPrime(n: Int): Boolean {
    if (n < 2) return false
    if (n == 2) return true
    if (n % 2 == 0) return false
    var i = 3
    while (i * i <= n) {
        if (n % i == 0) return false
        i += 2
    }
    return true
}

// 9. Конвертер температуры
enum class TemperatureScale { CELSIUS, FAHRENHEIT }

fun convertTemperature(value: Double, from: TemperatureScale, to: TemperatureScale): Double {
    return when (from) {
        TemperatureScale.CELSIUS -> when (to) {
            TemperatureScale.CELSIUS -> value
            TemperatureScale.FAHRENHEIT -> value * 9.0 / 5.0 + 32
        }
        TemperatureScale.FAHRENHEIT -> when (to) {
            TemperatureScale.CELSIUS -> (value - 32) * 5.0 / 9.0
            TemperatureScale.FAHRENHEIT -> value
        }
    }
}

// Демонстрация работы всех функций
fun main() {
    println("1. Валидация пароля:")
    println("  \"Pass123!\" -> ${isValidPassword("Pass123!")}")   // true
    println("  \"pass123\" -> ${isValidPassword("pass123")}")     // false

    println("\n2. Форматирование номера телефона:")
    println("  89123456789 -> ${formatPhoneNumber("89123456789")}")

    println("\n3. Чётные числа из списка [1,2,3,4,5,6]:")
    println("  ${filterEvenNumbers(listOf(1,2,3,4,5,6))}")

    println("\n4. Сумма цифр числа 12345:")
    println("  ${sumOfDigits(12345)}")

    println("\n5. Случайный пароль длины 10:")
    println("  ${generateRandomPassword(10)}")

    println("\n6. Дубликаты в списке [1,2,3,2,4,5,3,6]:")
    println("  ${findDuplicates(listOf(1,2,3,2,4,5,3,6))}")

    println("\n7. Разворот строки \"Kotlin\":")
    println("  ${reverseString("Kotlin")}")

    println("\n8. Проверка на простое число:")
    println("  17 -> ${isPrime(17)}")
    println("  25 -> ${isPrime(25)}")

    println("\n9. Конвертер температуры:")
    val celsius = 25.0
    val fahrenheit = convertTemperature(celsius, TemperatureScale.CELSIUS, TemperatureScale.FAHRENHEIT)
    println("  $celsius°C = $fahrenheit°F")
    val backCelsius = convertTemperature(fahrenheit, TemperatureScale.FAHRENHEIT, TemperatureScale.CELSIUS)
    println("  $fahrenheit°F = $backCelsius°C")
}