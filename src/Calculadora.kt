fun main() {
    print("Ingresa tu peso (kg): ")
    val peso = readLine()!!.toDouble()

    print("Ingresa tu altura (metros): ")
    val altura = readLine()!!.toDouble()

    val imc: Double = peso / (altura * altura)

    val categoria = when {
        imc < 18.5 -> "Bajo peso"
        imc < 25.0 -> "Normal"
        imc < 30.0 -> "Sobrepeso"
        else       -> "Obesidad"
    }

    println("\nIMC: ${String.format("%.2f", imc)}")
    println("Categoría: $categoria")
}