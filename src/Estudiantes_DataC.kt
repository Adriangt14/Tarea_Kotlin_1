data class Estudiante(
    val nombre: String,
    val grado: Int,
    val notas: List<Double>
) {
    val promedio: Double
        get() = if (notas.isEmpty()) 0.0 else notas.average()
}

fun leerEstudiante(): Estudiante {
    print("Ingresa el nombre: ")
    val nombre = readLine()!!.trim()

    print("Ingresa el grado: ")
    val grado = readLine()!!.toInt()

    print("Cuantas notas van a ingresar?: ")
    val cantidad = readLine()!!.toInt()

    val notas = mutableListOf<Double>()
    repeat(cantidad) { i ->
        print("  Nota ${i + 1}: ")
        notas.add(readLine()!!.toDouble())
    }

    return Estudiante(nombre, grado, notas)
}

fun main() {
    print("Cuantos estudiantes van a ingresar? (por lo menos 5): ")
    val cantidad = readLine()!!.toInt()

    val estudiantes = mutableListOf<Estudiante>()
    repeat(cantidad) { i ->
        println("\n--- Estudiante ${i + 1} ---")
        estudiantes.add(leerEstudiante())
    }

    val aprobados = estudiantes
        .filter { it.promedio >= 70.0 }
        .sortedByDescending { it.promedio }

    println("\n=== TOP 3 ESTUDIANTES CON PROMEDIO MAYOR A 70 ===")
    aprobados.take(3).forEachIndexed { index, est ->
        println("${index + 1}. ${est.nombre} — Promedio: ${String.format("%.1f", est.promedio)}")
    }
}