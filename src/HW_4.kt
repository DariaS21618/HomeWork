fun main() {
    println("Кто ты, воин?")
    val name = readLine() ?: return
    println("Ты нормис (обычный покупатель) или пикми (VIP)?")
    val type = readLine()?.lowercase() ?: return

    val customer = if (type == "нормис") {
        Customers(name, 0)
    } else if (type == "пикми") {
        VIP_Customers(name, 0)
    } else {
        println("Неизвестный тип покупателя, создаю обычного.")
        Customers(name, 0)
    }
    println("Текущий баланс: ${customer.balance}")
    println("Хотите пополнить баланс? Да/Нет")
    val ans = readLine()?.lowercase() ?: return
    if (ans == "да") {
        println("Сколько денях хочешь покласть?")
        val amount = readLine()?.toIntOrNull()
        if (amount != null && amount > 0) {
            customer.TopUpBalance(amount)
        } else {
            println("Некорректная сумма")
        }
    } else {
        println("Сомнительно. Бедняков не обслуживаем, иди в бургеркинг")
        return
    }


    val courier = Courier("Данияр", speed = 0.6)

    println("Чем будешь подчевать??")
    println("1 — Пицца Детская (1500 денях)")
    println("2 — Суши 'Джигит сет' (1800 денях)")
    println("3 — Бургер Классический (450 денях)")

    val choice = readLine()?.toIntOrNull()

    val food = when (choice) {
        1 -> Pizza("Детская", 1500)
        2 -> Sushi("Джигит сет", 1800)
        3 -> Burger("Классический", 1200)
        else -> {
            println("Нет такого блюда, будешь есть пиццу по умолчанию.")
            Pizza("Детская", 1500)
        }
    }

    val orderSuccess = customer.OrderFood(food, courier, 0) // возвращает true или false

    if (orderSuccess) {
        println("Сколько до тебя ехать в км?")
        val distance = readLine()?.toDoubleOrNull() ?: return
        println("Окей, расстояние: $distance км")
        val order = Order(customer, courier, food, distance)
        order.process()
    } else {
        println("Заказ не состоялся, недостаточно средств.")
    }

}

open class Customers(val name: String, var balance: Int) {

    open fun TopUpBalance(amount: Int) {

        balance += amount
        println("Баланс пополнен на $amount денях. Текущий баланс: $balance денях")
    }

    open fun PayOrder(price: Int): Boolean {
        return if (price > balance) {
            false
        } else {
            balance -= price
            true
        }
    }

    open fun OrderFood(food: Food, courier: Courier, distance: Int): Boolean {
        return if (PayOrder(food.price)) {
            println("$name хочет заказать: ${food.name} за ${food.price} денях")
            println("Оплачено: ${food.price}, осталось денях: $balance")
            println("Поварята бегут готовить хрючево!")
            true
        } else {
            println("Сегодня еда отменяется - не хватает денях")
            false
        }
    }
}
class VIP_Customers(name: String, balance: Int) : Customers(name, balance) {

    private val discountedPrice = 10

    private fun discount(price: Int): Int {
        return price * (100 - discountedPrice)/100
    }

    override fun PayOrder(price: Int): Boolean {
        val discounted_price = discount(price)
        return if (discounted_price > balance) {
            false
        } else {
            balance -= discounted_price
            true
        }
    }

    override fun OrderFood(food: Food, courier: Courier, distance: Int): Boolean {
        val discounted_price = discount(food.price)

        return if (PayOrder(food.price)) {
            println("$name хочет заказать: ${food.name} за ${food.price} денях. Стоимость заказа со скидкой: $discounted_price")
            println("Оплачено: $discounted_price, осталось денях: $balance")
            println("Шеф-повар бежит готовить лакшери хрючево!")
            true
        } else {
            println("Сегодня еда отменяется - не хватает денях. Тут даже скидка бессильна")
            false
        }
    }
}


abstract class Food(val name: String, val price: Int) {
    abstract fun prepare()
}

open class Pizza(name: String, price: Int) : Food(name, price) {
    override fun prepare() {
        println("Пицца $name готовится в печи 10 минут")
    }
}

open class Sushi(name: String, price: Int) : Food(name, price) {
    override fun prepare() {
        println("Суши $name аккуратно заворачиваются поваром 7 минут")
    }
}

open class Burger(name: String, price: Int) : Food(name, price) {
    override fun prepare() {
        println("Бурген $name готовится по секретной формуле мистера Крабса 15 минут")
    }
}

interface Deliverable {
    fun deliver(food: Food, distance: Double, customer: Customers)
}

open class Courier(val name: String, val speed: Double) : Deliverable {
    open fun deliverTime(distance: Double): Double {
        return distance / speed
    }

    override fun deliver(food: Food, distance: Double, customer: Customers) {
        val time = deliverTime(distance).toInt()
        println("Курьер $name оценивает время доставки на расстояние $distance км как $time минут")
        println("Курьер $name доставляет заказ ${food.name} покупателю ${customer.name}. Время в пути: $time минут")
    }
}


class Order(val customer: Customers, val courier: Courier, val food: Food, val distance: Double) {

    var status: String = "Создан"

    open fun process() {
        println("=== Обработка заказа для ${customer.name} ===")
        status = "Готовится"
        food.prepare()
        status = "Доставляется"
        courier.deliver(food, distance, customer)
        status = "Завершён"
        println("Заказ с ${food.name} для ${customer.name} ${status.lowercase()}.")
    }
}
