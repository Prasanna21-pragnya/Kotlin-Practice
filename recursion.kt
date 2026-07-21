fun main(){
    print("Enter a number: ")
    var n = readLine()!!.toInt()
    println(recursiveFactorial(n))
}
fun recursiveFactorial(n: Int): Int {
    if (n==1)
        return 1
    else
        return n*recursiveFactorial(n-1)
}