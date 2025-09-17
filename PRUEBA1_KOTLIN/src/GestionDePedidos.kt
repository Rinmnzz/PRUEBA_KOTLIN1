import kotlinx.coroutines.delay


suspend fun mostrarEstado(estadoPedidos: EstadoDePedidos) {
    try {
        val necesitaDelay = when (estadoPedidos) {
            is EstadoDePedidos.Pendiente -> {
                println("Procesando pedido. .")
                true
            }
            is EstadoDePedidos.EnPreparacion -> {
                println("Su pedido está en preparación. . .")
                true
            }
            is EstadoDePedidos.Listo -> {
                println("Su pedido está listo!!")
                false
            }
            is EstadoDePedidos.Error -> {
                println("Hubo un error en su pedido :(")
                false
            }
        }

        if (necesitaDelay) delay(3000)

    } catch (e: Exception) {
        println("Error al mostrar el estado del pedido: ${e.message}")
    }


    delay(3000)
}



fun generarPedido(pedido: String, menu: List<producto>): MutableList<producto> {
    val listaIds = pedido.split(',')
        .mapNotNull { it.trim().toIntOrNull() }

    val pedidoCliente = listaIds.mapNotNull { id ->
        menu.find { it.id == id } ?: run {
            println("Producto con ID $id no encontrado en el menú.")
            null
        }
    }.toMutableList()

    return pedidoCliente
}


fun calcularTotal(pedidoCliente: List<producto>): Int {
    return pedidoCliente.sumOf { it.precio }
}

fun calcularDescuento(tipoCliente: Int, total: Int): Int {
    val descuento = when (tipoCliente) {
        1 -> 5
        2 -> 10
        3 -> 15
        else -> 0
    }

    return (total * descuento / 100)
}