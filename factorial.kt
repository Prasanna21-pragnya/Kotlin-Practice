fun main() {
    print("Enter a number: ")
    var n = readLine()!!.toInt()
    println(factorial(n))
}
// using factorial
 fun factorial(n: Int): Int {
    var fact = 1
    for(i in 1..n){
        fact *=i
    }
    return fact
}