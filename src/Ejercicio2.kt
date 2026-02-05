fun main(){
    println(calcularDescuento(600.0, true))
    println(calcularDescuento(300.0, false))
    println(calcularDescuento(45.0, true))
    println(calcularDescuento(150.0, false))
}
fun calcularDescuento(montoTotal: Double, esClienteFrecuente: Boolean): String {

    var descuento = 0.0

    if (esClienteFrecuente == true) {

        if (montoTotal >= 500) {
            descuento = 0.25
        } else if (montoTotal >= 200) {
            descuento = 0.15
        } else if (montoTotal >= 50) {
            descuento = 0.10
        } else {
            descuento = 0.05
        }

    } else {

        if (montoTotal >= 500) {
            descuento = 0.15
        } else if (montoTotal >= 200) {
            descuento = 0.10
        } else {
            descuento = 0.0
        }
    }

    val totalPagar = montoTotal - (montoTotal * descuento)
    val porcentaje = (descuento * 100).toInt()

    return "Monto original: $${"%.2f".format(montoTotal)} | " + "Descuento: $porcentaje% | " +
            "Total a pagar: $${"%.2f".format(totalPagar)}"
}
