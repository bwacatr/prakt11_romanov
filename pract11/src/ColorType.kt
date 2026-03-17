package ColorType
import kotlin.concurrent.timer

enum class ColorType {
    RED,
    BLUE,
    GREEN;

    fun names()
    {
        println("Красный, Голубой, Зеленый")
    }

    fun rgb(color : ColorType)
    {
        if (color == ColorType.RED)
        {

            println("$color - Красный(#ff0000)")
        }
        else if (color == ColorType.BLUE)
        {
            println("$color - Синий(#0000ff)")
        }
        else
        {
            println("$color - Зеленый(#00ff00)")
        }

    }

    fun randomizeColor () : ColorType
    {
        val random = kotlin.random.Random.nextInt(0, 2)
        when (random)
        {
            0 -> {
                println("Красный")
                return ColorType.RED
            }

            1 -> {println("Синий")
            return ColorType.BLUE}

            2 -> {println("Зеленый")
                return ColorType.GREEN}

            else -> return RED

        }

    }

    fun Definition(color : ColorType)
    {
        if (color == ColorType.RED)
        {

            println("Красный - область цветов в длинноволновой части видимого спектра, соответствует минимальным частотам электромагнитного излучения, воспринимаемого человеческим глазом.")
        }
        else if (color == ColorType.BLUE)
        {
            println("Синий - Спектральный синий цвет ощущается человеком под действием электромагнитного излучения с длинами волн в диапазоне 440—485 нм (иногда диапазон указывают шире — 420—490 нм). Один из основных цветов в системе КЗС (RGB).")
        }
        else
        {
            println("Зеленый - один из трёх наряду с красным и синим основной цвет в системе RGB. Зелёным считают цвет видимого электромагнитного излучения (света) с длинами волн, лежащими в диапазоне приблизительно 510—550 нм. В системе CMYK в полиграфии зелёный цвет получается при смешении жёлтого и сине-зелёного (циана).")
        }
    }










}