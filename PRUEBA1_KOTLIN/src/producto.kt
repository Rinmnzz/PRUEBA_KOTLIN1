open class producto (
    val id:Int,
    val nombre:String,
    val precio:Int,
    val categoria:String,
    ) {

    open fun mostrarProducto():String{
        return "N°: $id, Nombre del producto: $nombre, Precio: $precio, Categoria: $categoria"
    }


}