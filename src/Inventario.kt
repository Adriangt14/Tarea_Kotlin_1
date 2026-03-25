data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    var stock: Int
)

sealed class OpInventario {
    data class Exito(val datos: Any)      : OpInventario()
    data class Error(val mensaje: String) : OpInventario()
    object SinStock                       : OpInventario()
}

val inventario: MutableList<Producto> = mutableListOf()

fun List<Producto>.valorTotal(): Double =
    sumOf { it.precio * it.stock }

fun List<Producto>.buscarPorNombre(query: String): List<Producto> =
    filter { it.nombre.contains(query, ignoreCase = true) }

fun agregarProducto(producto: Producto): OpInventario =
    if (inventario.any { it.id == producto.id })
        OpInventario.Error("Ya existe un producto con ese ID  ${producto.id}")
    else {
        inventario.add(producto)
        OpInventario.Exito(producto)
    }

fun buscarPorId(id: Int): Producto? = inventario.find { it.id == id }

fun actualizarStock(id: Int, cantidad: Int): OpInventario {
    val producto = buscarPorId(id)
        ?: return OpInventario.Error("No se encuentra ningun producto con el ID $id ")
    return if (producto.stock + cantidad < 0)
        OpInventario.SinStock
    else {
        producto.stock += cantidad
        OpInventario.Exito(producto)
    }
}

fun listarDisponibles(): List<Producto> = inventario.filter { it.stock > 0 }

fun manejarResultado(op: OpInventario) = when (op) {
    is OpInventario.Exito    -> println("Operacion exitosa ${op.datos}")
    is OpInventario.Error    -> println("Ocurrio un error: ${op.mensaje}")
    is OpInventario.SinStock -> println("Stock insuficiente para esa operacion")
}

fun main() {
    println("Sistema de inventario")

    print("\n Cuantos productos quiere agregar? (ingrese un minimo de 5): ")
    val cantidad = readLine()!!.toInt()

    repeat(cantidad) { i ->
        println("\n Producto ${i + 1} ")
        print("ID: ");     val id     = readLine()!!.toInt()
        print("Nombre: "); val nombre = readLine()!!.trim()
        print("Precio: "); val precio = readLine()!!.toDouble()
        print("Stock: ");  val stock  = readLine()!!.toInt()

        manejarResultado(agregarProducto(Producto(id, nombre, precio, stock)))
    }

    println("\n Buscar por ID")
    print("ingrese ID a buscar: ")
    val idBuscar = readLine()!!.toInt()
    buscarPorId(idBuscar)
        ?.let { println("Producto encontrado: $it") }
        ?: println("Producto no encontrado")

    println("\n Buscar por nombre")
    print("Nombre: ")
    val query = readLine()!!.trim()
    val resultados = inventario.buscarPorNombre(query)
    if (resultados.isEmpty()) println("No hay resultados")
    else resultados.forEach { println("  $it") }

    println("\n Actualizar el stock")
    print("Ingrese ID del producto: ")
    val idStock = readLine()!!.toInt()
    print("Cantidad a sumar o restar (ejemplo: -5 o 10): ")
    val delta = readLine()!!.toInt()
    manejarResultado(actualizarStock(idStock, delta))

    println("\n Productos disponibles: ")
    listarDisponibles().forEach {
        println("  [${it.id}] ${it.nombre} | Precio: Q${it.precio} | Stock: ${it.stock}")
    }

    println("\nValor total del inventario: Q${String.format("%.2f", inventario.valorTotal())}")
}