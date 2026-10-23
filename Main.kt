

// Печатает два поля рядом.
fun printBothFields(player: Player, enemy: Player) {
    println("=== Поле игрока ${player.name} ===          === Поле игрока ${enemy.name} ===")
    print("  ")
    for (c in 0..9) print("$c ")
    print("          ")
    print("  ")
    for (c in 0..9) print("$c ")
    println()
    for (r in 0..9) {
        print("$r ")
        for (c in 0..9) print("${player.field()[r][c].toChar()} ")
        print("          ")
        print("$r ")
        for (c in 0..9) print("${enemy.field()[r][c].toChar()} ")
        println()
    }
}

// Точка входа. Демонстрируем работу класса Player.
fun main() {

    // Создаём двух игроков. Имя задаётся СРАЗУ в конструкторе.
    val player = Player("Вы")
    val enemy = Player("Компьютер")

    // Ставим корабли через методы - поле снаружи недоступно.
    player.placeShip(3, 2)
    player.placeShip(3, 3)
    player.placeShip(3, 4)
    player.placeShip(3, 5)

    enemy.placeShip(5, 7)
    enemy.placeShip(6, 7)
    enemy.placeShip(7, 7)

    // Печатаем оба поля рядом.
    printBothFields(player, enemy)
    println()

    // Регистрируем выстрелы.
    player.registerShot(true)  // попал
    player.registerShot(false) // промах
    player.registerShot(true)  // попал

    println(player.status())

    // Читаем статистику через get-еры.
    println("Выстрелов: ${player.shots}")
    println("Попаданий: ${player.hits}")

    // Проверяем reset.
    player.reset()
    println(player.status())
}
