fun celsiusAFahrenheit(c: Double): Double = (c * 9.0 / 5.0) + 32.0
fun fahrenheitACelsius(f: Double): Double = (f - 32.0) * 5.0 / 9.0
fun celsiusAKelvin(c: Double):    Double = c + 273.15

fun convertir(valor: Double, desde: String, hasta: String): Double =
    when ("$desde→$hasta") {
        "C→F" -> celsiusAFahrenheit(valor)
        "F→C" -> fahrenheitACelsius(valor)
        "C→K" -> celsiusAKelvin(valor)
        "K→C" -> valor - 273.15
        "F→K" -> celsiusAKelvin(fahrenheitACelsius(valor))
        "K→F" -> celsiusAFahrenheit(valor - 273.15)
        else  -> throw IllegalArgumentException("Conversion no soportada: $desde→$hasta")
    }

fun main() {
    println("Unidades Celsius, Fahrenheit, Kelvin")

    print("Ingresa el valor a convertir: ")
    val valor = readLine()!!.toDouble()

    print("Convertir desde (C/F/K): ")
    val desde = readLine()!!.uppercase().trim()

    print("Convertir hasta (C/F/K): ")
    val hasta = readLine()!!.uppercase().trim()

    val resultado = convertir(valor, desde, hasta)
    println("\n$valor°$desde = ${String.format("%.2f", resultado)}°$hasta")
}