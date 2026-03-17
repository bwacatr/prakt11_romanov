import ColorType.*
import DayOfWeek.*
import Status.*
fun main()
{
try
{
    var color : ColorType = ColorType.RED
    color = color.randomizeColor()

    color.names()
    color.rgb(color)
    color.Definition(color)

    println()

    var day : DayOfWeek = DayOfWeek.Monday
    day = day.randomizeDay()

    println("Все дни недели")
    day.AllDays()
    println()


    var isWeekend : Boolean = day.IsWeekend(day)
    if (isWeekend == true)
    {
        println(day.name)
        println("Сегодня выходной")
    }
    else
    {
        println(day.name)
        println("Сегодня рабочий день")
    }

    println("Введите день недели с большой буквы на английском")
    var currentDay = readln()
    println("Следующий день: ${day.nextDay(currentDay)}")

    println()

    var status  : Status = Status.Delivered
    status = status.randomizeStatus()

    println("Все состояния:")
    status.AllStatus()
    println()

    print("Готовность: ")
    status.Readiness(status)

    println("Введите кол-во денег, а затем цену заказа")
    var money : Int = readln().toInt()
    var price : Int = readln().toInt()
    money = status.Pay(money,price)

    println("оставшиеся деньги: $money")


}
catch (e: Exception)
{
    println("Неверный тип данных")
}
}
