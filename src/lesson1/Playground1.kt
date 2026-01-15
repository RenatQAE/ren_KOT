package lesson1

import java.util.Scanner

public class Playground1 {
    var name: String = "Ren";
    var age: Int  = 44;
    var temp: Double = 36.6;
    var temp2: Float = 32.0f;
    var isOnline: Boolean = true;

}

fun main(){
    val a = 10
    val b = 3

    val c = (a+b)

//    println(c)
//    println(a-b)
//    println(a*b)
//    println(a/b)
//    println(a%b)
//    println(a>b)
//    println(a<b)
//    println(a<=b)
//    println(a<=b)
//
//    println(a==b)
//    println(a!=b)

//    println((5>3) &&(3<10))
//    println((5<3) || (3<10))
//    println((5<3) && (3<10))
//    println(!(5>13))
    val scanner = Scanner(System.`in`)
    val name = scanner.nextLine()
    println(name)
    val age = readln()
    println(age)


}