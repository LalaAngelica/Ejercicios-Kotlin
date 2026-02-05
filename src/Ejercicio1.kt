fun main() {
    println(mayorDeTres(5, 10, 3))    // El mayor es 10
    println(mayorDeTres(7, 7, 2))     // Empate entre 7 y 7
    println(mayorDeTres(-5, -5, -5))  // Los tres números son iguales: -5
    println(mayorDeTres(0, -10, 5))   // El mayor es 5

}
fun mayorDeTres(a: Int, b: Int, c: Int): String {

    var resultado = ""
    if (a == b && b == c) {
        resultado = "Los tres números son iguales: $a"
    } else {
        if (a >= b && a >= c) {
            if (a == b) {
                resultado = "Empate entre $a y $b"
            } else if (a == c) {
                resultado = "Empate entre $a y $c"
            } else {
                resultado = "El mayor es $a"
            }
        } else if (b >= a && b >= c) {
            if (b == c) {
                resultado = "Empate entre $b y $c"
            } else {
                resultado = "El mayor es $b"
            }
        } else {
            resultado = "El mayor es $c"
        }
    }
    return resultado
}
