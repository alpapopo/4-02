import kotlin.random.Random
fun main() {
    // Шаг 1: Определяем алфавит — ровно 31 буква, как в условии задачи
    val ALPH = "АБВГДЕЖЗИКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ"
    // Шаг 2: Ввод и обработка исходного сообщения
    print("Сообщение: ")
    val inputMsg = readLine()?.uppercase() ?: ""  // Читаем строку и делаем ЗАГЛАВНЫМИ
    // Оставляем ТОЛЬКО те символы, которые есть в нашем алфавите
    val msg = inputMsg.filter { it in ALPH }
    // Шаг 3: Ввод вспомогательного символа (для нечётной длины)
    print("Вспомогательный символ: ")
    // Берём первую букву из ввода, если ввод пустой — будет 'Я'
    var filler = readLine()?.uppercase()?.firstOrNull() ?: 'Я'
    // Если введённый символ не входит в алфавит — заменяем на 'Я'
    if (filler !in ALPH) filler = 'Я'

    // Шаг 4: Делаем длину сообщения чётной (обязательно для биграмм)
    val finalMsg = if (msg.length % 2 == 1) {
        msg + filler  // Добавляем вспомогательный символ в конец
    } else {
        msg  // Оставляем как есть
    }
    // Шаг 5: Спрашиваем пользователя — какую таблицу использовать?
    print("Типовая таблица? (y/n): ")
    val useStandard = readLine()?.lowercase()?.startsWith('y') == true
    // Шаг 6: Генерируем список из 961 трёхзначного числа
    val codes = if (useStandard) {
        // Типовая таблица: числа идут подряд от 001 до 961
        (1..961).map { "%03d".format(it) }
    } else {
        // Случайная таблица: перемешиваем числа от 1 до 999 и берём первые 961
        val shuffledNumbers = (1..999).shuffled(Random)
        shuffledNumbers.take(961).map { "%03d".format(it) }
    }

    // Шаг 7: Создаём шифровальную таблицу как "словарь"
    // Ключ — пара букв (например, 'А' и 'Б'), значение — трёхзначное число ("002")
    val table = mutableMapOf<Pair<Char, Char>, String>()
    var index = 0
    for (rowChar in ALPH) {          // Перебираем первую букву пары (строка)
        for (colChar in ALPH) {      // Перебираем вторую букву пары (столбец)
            table[rowChar to colChar] = codes[index]  // Записываем число в таблицу
            index++
        }
    }

    // Шаг 8: Разбиваем сообщение на биграммы (пары букв)
    val bigrams = finalMsg.chunked(2)  // "АБРА" → ["АБ", "РА"]

    // Шаг 9: Шифруем каждую биграмму, заменяя её на число из таблицы
    val encrypted = bigrams.map { bigram ->
        table[bigram[0] to bigram[1]]!!  // !! — уверены, что пара есть в таблице
    }

    // Шаг 10: Выводим результат
    println()
    println(bigrams.joinToString(" "))      // Исходные биграммы: АБ РА МО ВЯ
    println(encrypted.joinToString(" "))    // Зашифрованное:    002 466 355 093

    // Шаг 11: Выводим полную шифровальную таблицу (31x31)
    println("\nШифровальная таблица:")

    // Сначала выводим заголовок — буквы по горизонтали
    print("   ")  // Отступ под левую колонку с буквами
    for (letter in ALPH) {
        print("%4c".format(letter))  // Каждая буква занимает 4 позиции
    }
    println()

    // Теперь выводим каждую строку таблицы
    for (rowLetter in ALPH) {
        print("$rowLetter ")  // Буква слева (номер строки)
        for (colLetter in ALPH) {
            val code = table[rowLetter to colLetter]!!
            print("%4s".format(code))  // Каждое число — в поле шириной 4
        }
        println()  // Переход на новую строку
    }
}