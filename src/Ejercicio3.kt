fun main(){
    println(convertirNota(95.5, "Matemáticas"))
    println(convertirNota(82.0, "Historia"))
    println(convertirNota(65.3, "Física"))
    println(convertirNota(45.0, "Química"))
    println(convertirNota(105.0, "Biología"))
}
fun convertirNota(nota: Double, curso: String): String {

    var letra = ""
    var descripcion = ""

    if (nota < 0 || nota > 100) {
        return "Error: nota inválida ($nota). Debe estar entre 0 y 100."
    }

    if (nota >= 90) {
        letra = "A"
        descripcion = "Excelente"
    } else if (nota >= 80) {
        letra = "B"
        descripcion = "Notable"
    } else if (nota >= 70) {
        letra = "C"
        descripcion = "Aprobado"
    } else if (nota >= 60) {
        letra = "D"
        descripcion = "Aprobado mínimo"
    } else {
        letra = "F"
        descripcion = "Reprobado"
    }

    return "Curso: $curso | Nota: $nota -> $letra ($descripcion)"
}
