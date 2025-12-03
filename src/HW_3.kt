fun main(){
    /*while(true) {
        calculator()
    }*/
    arrays()
}

fun calculator() {
        println("Дрыц тыц - какулятор, вводи числа")
        val exp = readLine() ?: return

        val operators: Array<Char> = arrayOf('+', '-', '/', '*', '^', '%')
        val operator: Char? = exp.firstOrNull { it in operators }
        if (operator == null) {
            println("Сомнительно...")
            return
        }

        val parts = exp.split(operator)
        if (parts.size != 2) {
            println("Ты точно умеешь пользоваться калькулятором?! Такого оператора нет в Котлине")
            return
        }

        val a = parts[0].toDoubleOrNull()
        val b = parts[1].toDoubleOrNull()

        if (a == null || b == null) {
            println("Кажется, чего-то не хватает... Может быть второго числа?")
            return
        }

        val result = when (operator) {
            '+' -> a + b
            '-' -> a - b
            '*' -> a * b
            '%' -> a % b
            '/' -> {
                if (b == 0.0) {
                    println("Вапщета на 0 только лохи делят, не делай так")
                    return
                }
                a / b
            }

            else -> {
                println("Што то пошло не так, переделывай")
                return
            }
        }
        println("Вот такое вот получилось: $result")

    }

    fun arrays(){
        val users = arrayOf("Arina", "Alisher", "Anastasia", "Max1k")
        val age = arrayOf(17, 20, 18, 52)
        for (i in users.indices){
                println("${users[i]} ${age[i]}")
            }
        }