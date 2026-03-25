data class Contacto(
    val nombre: String,
    val telefono: String?,
    val email: String?
)

val directorio: MutableMap<String, Contacto?> = mutableMapOf()

fun buscarContacto(id: String): Contacto? = directorio[id]

fun agregarContacto() {
    print("ID del contacto: ")
    val id = readLine()!!.trim()

    print("Nombre: ")
    val nombre = readLine()!!.trim()

    print("Teléfono (Enter para omitir): ")
    val telefonoInput = readLine()!!.trim()
    val telefono = if (telefonoInput.isEmpty()) null else telefonoInput

    print("Email (Enter para omitir): ")
    val emailInput = readLine()!!.trim()
    val email = if (emailInput.isEmpty()) null else emailInput

    directorio[id] = Contacto(nombre, telefono, email)
    println("Contacto agregado.")
}

fun mostrarContacto(id: String) {
    println("\n Ingrese ID: $id ")
    buscarContacto(id)?.let { contacto ->
        println("Nombre   : ${contacto.nombre}")
        println("Teléfono : ${contacto.telefono ?: "No disponible"}")
        println("Email    : ${contacto.email    ?: "No disponible"}")
    } ?: println("Contacto no encontrado.")
}

fun main() {
    println(" Agenda de contactos ")

    print("Cuantos contactos deseas agregar? (minimo 4): ")
    val cantidad = readLine()!!.toInt()

    repeat(cantidad) { i ->
        println("\n Contacto ${i + 1} ")
        agregarContacto()
    }

    println("\n Buscar contactos ")
    print("Ingresa el ID a buscar: ")
    val idBuscar = readLine()!!.trim()
    mostrarContacto(idBuscar)
}