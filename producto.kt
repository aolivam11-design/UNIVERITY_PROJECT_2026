import java.time.LocalDateTime
import java.util.Date

data class producto (
    val codigo: String? = null,
    var description: String? = null,
    var categoria: String? = null,
    var cantidad: Int,
    var unidad : Int? = null, //unidad de medida del producto, tipo, quintales y eso.
    var ubicación: String? = null,
    var proveedor: String? = null,
    var precioUnit: Double,
    var cantmin: Int,
    val fechaIngreso: LocalDateTime? = null,
    var acciones: String,
    var notas: String? = null
) {
    fun CritStok(): Boolean {
        return if (cantidad <= cantmin) {
            true
        } else false
    }

    fun ValorTotal(): Double {
        return cantidad * precioUnit
    }

    fun abastecer(unidades: Int) { //las unidades son lo que el admin ingresa
        cantidad += unidades
    }

    fun venta(unidades: Int): Boolean {//las unidades son lo que el admin descuenta debido a la compa
        return if (cantidad >= unidades) {
            cantidad -= unidades
            true
        } else {
            false
        }
    }


}
