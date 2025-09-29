import kotlin.random.Random

class Core() {

    fun start() {

        println(
            """                 Игра Дуэль 
            Сражайтесь пока не кончится здоровье! 
            Игрок 1, выберите персонажа:
            1. Паладин 
            2. Разбойник 
            3. Лучник 
            """
        )
        val choise1 = readln().toInt()
        var player1 = when (choise1) {
            1 -> Paladin("Игрок 1")
            2 -> Outlaw("Игрок 1")
            3 -> Archer("Игрок 1")
            else -> Paladin("Игрок 1")
        }


        println(
            """Игрок 2, выберите персонажа:
            1. Паладин
            2. Разбойник
            3. Лучник 
            """
        )
        var choise2 = readln().toInt()
        var player2 = when (choise2) {
            1 -> Paladin("Игрок 2")
            2 -> Outlaw("Игрок 2")
            3 -> Archer("Игрок 2")
            else -> Paladin("Игрок 2")
        }
        println("Выбор сделан: ${player1.toString()} против ${player2.toString()}")
    }


    fun fight(player1: Player, player2: Player) {
        println("Бой начинается!")
        var hod = 1

        while (player1.hp > 0 && player2.hp > 0) {
            println("\nХод $hod")


            val play1 = Random.nextInt(1, 6)
            println("${player1.name} бросает кубик: $play1")

            var damage1 = player1.attack * play1 / 6
            damage1 -= player2.armor
            if (damage1 < 0) damage1 = 0

            player2.hp -= damage1
            if (player2.hp < 0) player2.hp = 0

            println("${player2.name} получил $damage1 урона. Осталось здоровья: ${player2.hp}")

            if (player2.hp <= 0) {
                println("\n Победитель: ${player1.name}")
                break
            }


            val play2 = Random.nextInt(1, 6)
            println("${player2.name} бросает кубик: $play2")

            var damage2 = player2.attack * play2 / 6
            damage2 -= player1.armor
            if (damage2 < 0) damage2 = 0

            player1.hp -= damage2
            if (player1.hp < 0) player1.hp = 0

            println("${player1.name} получил $damage2 урона. Осталось здоровья: ${player1.hp}")

            if (player1.hp <= 0) {
                println("\n Победитель: ${player2.name}")
                break
            }

            hod++
        }
    }

}

