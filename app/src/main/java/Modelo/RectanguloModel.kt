package Modelo

import Contrato.RectanguloContrato
import kotlin.math.sqrt

class RectanguloModel: RectanguloContrato.RectanguloModel {



    override fun CalcularArea(base: Float, altura: Float): Float {
        val area: Float = base * altura
        return area;
    }

    override fun CalcularPerimetro(base: Float, altura: Float): Float {
        val perimetro: Float
        return (base+ altura + base +altura ).also { perimetro = it }

    }

    override fun ValidarTipoFigura(base: Float, altura: Float): String {
        if (base==altura) {
            return "Cuadrado"
        } else {
            return "Rectangulo"
        }
    }

    override fun ValidarRectangulo(base: Float, altura: Float): Boolean {

        if (base==altura) {
            return  false
        } else {
            return true
        }
    }

}