import kotlinx.coroutines.runBlocking

fun main() = runBlocking {


    val menu = listOf<producto>(
        comida(1, "Hamburguesa Clásica", 8990, "Comida",  false),
        comida(2, "Salmón Grillado", 15990, "Comida",  true),
        bebida(3, "Coca-cola", 1990, "Bebida",  "mediana"),
        bebida(4, "Jugo Natural", 2990, "Bebida",  "chica")
    )


    println("=== MENÚ ===")
    menu.forEach { println("Opción: ${it.id} --> ${it.nombre}") }


    val pedido = mutableListOf<Int>()
    var agregarMas = true

    while (agregarMas) {
        print("Ingrese una opción (1-4): ")
        val resp = readLine()?.toIntOrNull()

        if (resp == null || resp !in 1..4) {
            println("Opción no válida")
            continue
        }


        pedido.add(resp)

        print("Desea agregar otro producto? (S/N): ")
        val resp2 = readLine()?.uppercase() ?: "N"
        agregarMas = resp2 != "N"
    }


    var tipoCliente: Int?
    while (true) {
        print("Tipo de cliente 1:Regular, 2:VIP, 3:Premium: ")
        tipoCliente = readLine()?.toIntOrNull()
        if (tipoCliente != null) break
        println("Ingrese una opción válida")
    }

    println(
        when (tipoCliente) {
            1 -> "Tipo cliente: Regular"
            2 -> "Tipo cliente: VIP"
            3 -> "Tipo cliente: Premium"
            else -> "Tipo de cliente no válido, no se aplicará descuento"
        }
    )


    mostrarEstado(EstadoDePedidos.Pendiente)
    mostrarEstado(EstadoDePedidos.EnPreparacion)


    val pedidoCliente = generarPedido(pedido.joinToString(","), menu)

    val total = calcularTotal(pedidoCliente)
    val descuento = calcularDescuento(tipoCliente!!, total)
    val iva = ((total - descuento) * 0.19).toInt()
    val totalPagar = (total - descuento + iva).toInt()


    println("\n=== RESUMEN DEL PEDIDO ===")
    pedidoCliente.forEach { println("- ${it.nombre} $${it.precio}") }
    println("Subtotal: $total $")
    println(
        when (tipoCliente) {
            1 -> "Descuento Regular (5%): -$descuento"
            2 -> "Descuento VIP (10%): -$descuento"
            3 -> "Descuento Premium (15%): -$descuento"
            else -> "No se aplicó descuento"
        }
    )
    println("IVA (19%): $iva")
    println("Total a pagar: $totalPagar")

    mostrarEstado(EstadoDePedidos.Listo)
}
