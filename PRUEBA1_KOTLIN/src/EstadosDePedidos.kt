sealed class EstadoDePedidos {
    object Pendiente : EstadoDePedidos()
    object EnPreparacion : EstadoDePedidos()
    object Listo : EstadoDePedidos()
    object Error : EstadoDePedidos()
}