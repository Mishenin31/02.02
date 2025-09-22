//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Введите строку:")
    val input = readLine() ?: return

    val result = countCharacters(input)
    printResult(result)
}

fun countCharacters(input: String): Map<Char, Int> {
    val characterCount = mutableMapOf<Char, Int>()

    for (char in input) {
        characterCount[char] = characterCount.getOrDefault(char, 0) + 1
    }

    return characterCount
}

fun printResult(characterCount: Map<Char, Int>) {
    // Сортируем по ключу (символу) и выводим результат
    characterCount.toSortedMap().forEach { (char, count) ->
        println("$char - $count")
    }
}
