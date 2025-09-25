package Presentador

import Contrato.RectanguloContrato
import Modelo.RectanguloModel

class RectanguloPresenter(private val vista: RectanguloContrato.RectanguloView): RectanguloContrato.RectanguloPresentador{

    private val model: RectanguloContrato.RectanguloModel= RectanguloModel()



    override fun CalcularArea(base: Float, altura: Float) {
        if (model.ValidarRectangulo(base,altura )) {
            val area = model.CalcularArea(base,altura)
            vista.ShowPerimetro(area)
        }else{
            vista.ShowError()
        }

    }

    override fun CalcularPerimetro(base: Float, altura: Float) {
        if (model.ValidarRectangulo(base,altura )) {
            val perimetro = model.CalcularPerimetro(base,altura)
            vista.ShowPerimetro(perimetro)
        }else{
            vista.ShowError()
        }
    }

    override fun CalcularTipoFigura(base: Float, altura: Float) {
        val tipo = model.ValidarTipoFigura(base,altura)
        if (tipo=="No valido" ) {
            vista.ShowError()

        }else{
            vista.ShowTipoFigura(tipo)
        }
    }

}






