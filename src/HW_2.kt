/*Задание  1*/
fun main() {
    print("Введите время: ")
    val time = readLine()
    when (time) {
        "09:00" -> println("Проснуться")
        "10:00" -> println("Поехать на работу")
    }


    /*Задание 2*/
    print("Введите температуру: ")
    val temp = readLine()?.toIntOrNull()

    if (temp == null) {
        println("Вы ввели не число")
        return
    }
    if (temp>= 0 && temp<=7) {
        println("Холодно")
    }
    else if (temp> 7 && temp <= 14){
        println("Ну вроде норм")
    }
    else if (temp> 14 && temp<= 22){
        println("Тепло")
    }
    else if (temp<0)
        println("Ледниковый период")
    else{
        println("Глобальное потепление")
    }
}
