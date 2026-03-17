package DayOfWeek
enum class DayOfWeek {
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday,
    Sunday;

    fun IsWeekend(date : DayOfWeek) : Boolean
    {
        when (date)
        {
            DayOfWeek.Sunday -> return true
            DayOfWeek.Saturday -> return true
            else -> return false
        }
    }

    fun nextDay(date: String) : DayOfWeek
    {
        when (DayOfWeek.valueOf(date))
        {
            Monday -> return DayOfWeek.Tuesday
            Tuesday -> return DayOfWeek.Wednesday
            Wednesday -> return DayOfWeek.Thursday
            Thursday -> return DayOfWeek.Friday
            Friday -> return DayOfWeek.Saturday
            Saturday -> return DayOfWeek.Sunday
            Sunday -> return DayOfWeek.Monday
        }
    }

    fun AllDays()
    {
        println("monday, tuesday, wednesday, thursday, friday, saturday, sunday.")
    }

    fun randomizeDay() : DayOfWeek
    {
        val random = kotlin.random.Random.nextInt(0, 6)

        when (random)
        {
            0 -> return DayOfWeek.Monday
            1 -> return DayOfWeek.Tuesday
            2 -> return DayOfWeek.Wednesday
            3 -> return DayOfWeek.Thursday
            4 -> return DayOfWeek.Friday
            5 -> return DayOfWeek.Saturday
            6 -> return DayOfWeek.Sunday

            else -> return DayOfWeek.Monday
        }

    }
}