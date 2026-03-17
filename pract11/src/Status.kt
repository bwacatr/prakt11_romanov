package Status
enum class Status {
    OrderReceived,
    Baking,
    Ready,
    BeingDelivered,
    Delivered;

    fun AllStatus()
    {
        println("Заказ получен\n" +
                "Готовка\n" +
                "Заказ готов к передаче курьеру\n" +
                "Заказ передан курьеру\n" +
                "Доставлен")
    }

    fun randomizeStatus() : Status
    {
        val random = kotlin.random.Random.nextInt(0, 4)

        when (random)
        {
            0 -> return Status.OrderReceived
            1 -> return Status.Baking
            2 -> return Status.Ready
            3 -> return Status.BeingDelivered
            4 -> return Status.Delivered

            else -> return Status.OrderReceived
        }

    }

    fun Readiness(status: Status)
    {
        if (status == Status.OrderReceived)
        {
            println("20%")
        }
        else if (status == Status.Baking)
        {
            println("40%")
        }
        else if (status == Status.Ready)
        {
            println("60%")
        }
        else if (status == Status.BeingDelivered)
        {
            println("80")
        }
        else if (status == Status.Delivered)
        {
            println("100%")
        }
    }

    fun Pay(money : Int, price : Int) : Int
    {
        if (money >= price)
        {
            println("Заказ оплачен")
            return money - price

        }
        else
        {
            println("Недостаточно денег")
            return -1
        }
    }
}