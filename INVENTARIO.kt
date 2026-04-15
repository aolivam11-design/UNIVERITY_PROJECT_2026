package org.example

class INVENTARIO(
    val id: String,
    val nombre: String
)
{
    var ListaProductos= mutableListOf<producto>() //para los productos

    fun agregarProducto(Producto: producto) {
        ListaProductos.add(Producto) /*recordar que hay que poner lo que recolectó ya en la
        app*/
    }

    fun mostrarLista(){ /* esto solo devuelve los datos de las variables, ya en la app hay que hacer el otro para print
    en la tabla de la función*/
        val listaProductos = ListaProductos
        for(e in ListaProductos){
            val codigo=e.codigo
            var description = e.description
            var categoria = e.categoria
            var cantidad = e.cantidad
            var unidad = e.unidad
            var ubicación = e.ubicación
            var proveedor = e.proveedor
            var precioUnit = e.precioUnit
            var cantmin= e.cantmin
            val fechaIngreso= e.fechaIngreso
            var acciones= e.acciones
            var notas= e.notas
        }
    }

    fun darDatosDeProducto(dato: String){
        val ped= ListaProductos.find { it.codigo == dato}
        val description= ped?.description
        val categoria= ped?.categoria
        val cantidad= ped?.cantidad
        val unidad= ped?.unidad
        val ubicación= ped?.ubicación
        val proveedor = ped?.proveedor
        val precioUnit= ped?.precioUnit
        val cantmin= ped?.cantmin
        val fechaIngreso= ped?.fechaIngreso
        val acciones= ped?.acciones
        val notas= ped?.notas
    }

    fun modificarProducto(Producto: producto){}

    fun productosEnAlerta(){
        val listaProductos = ListaProductos
        for(e in ListaProductos){
            val necesidad= e.CritStok()
            if (necesidad==true) {
                val nece: String= "${e.codigo} le faltan productos" //poner esto en el mensaje de la app
            }
        }
    }

    fun mostrarTotalInventario(){
        val listaProductos = ListaProductos
        var suma: Double = 0.0
        for(e in ListaProductos){
            var su: Double= e.ValorTotal()
            suma += su
        }
        val mensajesuma: String= "Suma de total: $suma" //mostrar eso en un mensaje en en la app
    }

    fun Abastecer(dato: String, canti: Int):producto?{

        val ped= ListaProductos.find { it.codigo == dato }

        val mensajeCantidadRequerida: String="Cuanto quieres abastecer de ${ped?.codigo}"
        var unidades= canti

        ped!!.abastecer(unidades)
        val mensajeFinal: String= "Se han re abastecido el producto ${ped.codigo}, ahora son ${ped.cantidad}"

        return  ped
    }
}
