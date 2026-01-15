package homeworkLesson1

fun main() {

    // Калькулятор

    println("Добро пожаловать! \n Это программа - калькулятор!")
    println("Введите первое значение")
    val a = readln().toInt()
    println("Введите второе значение")
    val b = readln().toInt()
    println("Введите допустимый символ ( + сумма , - вычетание, * умножение, / деление")
    val symbol = readln()

    fun sum(){
        val sum = a+b
        println(sum)
    }
    fun subtraction(){
        val sum = a-b
        println(sum)
    }

    fun multiplication(){
        val sum = a*b
        println(sum)
    }

    fun division(){
        val sum = a/b
        println(sum)
    }

    if(symbol=="+"){
        sum()
    }
    else if (symbol=="-"){
        subtraction()
    }
    else if (symbol=="*"){
        multiplication()
    }
    else if ( symbol == "/"){
        division()
    }
    else {
        println("Вы ввели неверный символ!")
    }

    // 2 средний возраст
    // создаю массив с возростом 3 пользователей
    println("Введите возвраст 3 пользователей")
    val users = arrayOf(readln().toInt(),readln().toInt(),readln().toInt())
    // высчитываю среднее значение
    val avgUserAge: Int = users.sum()/users.size
    println("средний возраст 3 введенный пользователей "+avgUserAge)

    // 3 задание if/else
    val moneyInPocket = readln().toInt()
    val isHungry = readln().toBoolean()

    if (isHungry == true && moneyInPocket >=500){
        println("Купите пиццу")
    }
    else if ( isHungry == true && moneyInPocket < 500){
        println("Купите Доширак")
    }
    else if ( isHungry == false && moneyInPocket >= 500){
        println("Сходите в кино")
    }
    else if ( isHungry == false && moneyInPocket < 500){
        println("Сходите на прогулку")
    }
    else {
        println("Значение не распознано")
    }
}