class comida (
    id: Int,
    nombre: String,
    precio: Int,
    categoria: String,

    val premium: Boolean
): producto (id,nombre,precio,categoria ) {

    override fun mostrarProducto(): String {
        return super.mostrarProducto() + if (premium)
                    " ,Premium: Si" else " ,Premium: No"
    }
}
