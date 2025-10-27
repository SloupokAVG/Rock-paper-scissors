import kotlin.random.Random

fun convertChoiceToText(choice: Int): String {
    return when (choice) {
        1 -> "Камень"
        2 -> "Ножницы"
        3 -> "Бумага"
        else -> "Неизвестно"
    }
}

fun main() {
    while (true) {
        println("Выберите: 1 - Камень, 2 - Ножницы, 3 - Бумага")

        val input = readLine()
        val playerChoice = input?.toIntOrNull()

        // Проверяем на null и на диапазон
        if (playerChoice == null || playerChoice !in 1..3) {
            println("Ошибка ввода! Введите число от 1 до 3")
            continue
        }

        val computerChoice = Random.nextInt(1, 4)

        val playerText = convertChoiceToText(playerChoice) // Теперь playerChoice - Int, а не Int?
        val computerText = convertChoiceToText(computerChoice)

        println("Ваш выбор: $playerText")
        println("Выбор компьютера: $computerText")

        if (playerChoice == computerChoice) {
            println("Ничья! Играем снова...\n")
            continue
        }

        when {
            playerChoice == 1 && computerChoice == 2 -> println("Вы победили! Камень ломает ножницы")
            playerChoice == 2 && computerChoice == 3 -> println("Вы победили! Ножницы режут бумагу")
            playerChoice == 3 && computerChoice == 1 -> println("Вы победили! Бумага накрывает камень")
            else -> println("Компьютер победил! $computerText бьет $playerText")
        }
        break
    }
}