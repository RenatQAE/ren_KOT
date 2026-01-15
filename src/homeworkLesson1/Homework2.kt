package homeworkLesson1

fun main() {
   // 1
    println("Введите оценку от 1 до 5")
    val rating = readln()
    println("Введите комментарий")
    val comment = readln()
    println("Спасибо за Вашу оценку!")
    println("Вы поставили:$rating")
    println("Вы оставили комментарий:$comment")

  // 2 Сделайте что бы у вас в консоле было так же
    println("Enter your parents name:")
    val parentsName = readln()
    println("How old is your he/she?")
    val age = readln()
    println("You enter name: $parentsName")
    println("He/SHe is: $age years old")

    //3  у ивана 5 яблок у Димы на 7 больше
    val Ivan: Int = 5
    val Dima: Int = Ivan + 7
    val sum: Int = Ivan + Dima
    println("У друзей $sum Яблок")

    //  4 в одну строку инфу о юзере
    println("user name:")
    val userName = readln()
    println("How old is your he/she?")
    val userAge = readln()
    println("sex?( male/female )")
    val userSex = readln()
    println("Weight")
    val userWeight = readln()
    println("height?")
    val userHeight = readln()
    print(userName+""+userAge+""+userSex+""+userWeight+""+userHeight)


}