package homeworkLesson1

fun main() {

    // 1 создал массив с именами
    var familyNames = arrayOf("Renat","Alina","Gulshat","Gulnara")



    // вывести в консоль имена всех членов семью через метод println()
    // создаю метод, что бы было легче поддерживать и не дублировать код
    fun getNamesPrintln(){
        for (name in familyNames){
            println(name)
        }
    }
    // вызываю метод
    getNamesPrintln()
    // 2 вывести в консоль имена всех членов семью через метод println() в 1 строчку
    // создаю метод, что бы было легче поддерживать и не дублировать код
    fun getNamesPrint(){
        for (name in familyNames){
            print(name+" ")
        }
    }
    //Вызываю метод
    getNamesPrint()

    // 3 вывести в консоль имена всех членов семью через метод print() но с новой строки
    // создаю метод, что бы было легче поддерживать и не дублировать код
    fun getNamesPrintWithSlash(){
        for (name in familyNames){
            print("\n"+name)
        }
    }
    //Вызываю метод
    getNamesPrintWithSlash()

    // 4 вывести в консоль имена всех членов семью через метод print() в двойных и одинарных ковычках
    // создаю метод, что бы было легче поддерживать и не дублировать код
    fun getNamesPrintWithQuotes(){
        for (name in familyNames){
            println("\n"+'\"'+name+'\"')
            println("\n"+'\''+name+'\'')
            println("\n"+'\"'+'\''+name+'\''+'\"')
        }
    }
    //Вызываю метод
    getNamesPrintWithQuotes()


}