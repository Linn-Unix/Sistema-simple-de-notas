fun main() {
    val notas = listOf(6.5, 3.8, 4.0, 5.2, 2.9, 7.0)

    println("Lista completa de notas:")
    for (nota in notas) {
        println(nota)
    }

    val notasAprobadas = notas.filter { nota -> nota >= 4.0 }
    println("\nNotas aprobadas:")
    for (nota in notasAprobadas) {
        println(nota)
    }

    val promedio = notas.average()
    println("\nPromedio: ${"%.2f".format(promedio)}")

    val notaEvaluar = 5.5
    println("\n¿La nota $notaEvaluar está aprobada? ${estaAprobado(notaEvaluar)}")

    println("\nEvaluación de todas las notas:")
    for (nota in notas) {
        println("Nota $nota -> Aprobado: ${estaAprobado(nota)}")
    }
}

fun estaAprobado(nota: Double): Boolean {
    return nota >= 4.0
}