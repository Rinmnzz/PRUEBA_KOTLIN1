class bebida(
    id: Int,
    nombre: String,
    precio: Int,
    categoria: String,

    val tamaño: String
) : producto(id, nombre, precio, categoria
) {

    override fun mostrarProducto(): String {
        return super.mostrarProducto() + when (tamaño.lowercase()) {
            "chica" -> " ,Tamaño: Chica"
            "mediana" -> " ,Tamaño: Mediana"
            else -> " ,Tamaño: Grande"
        }
    }
}