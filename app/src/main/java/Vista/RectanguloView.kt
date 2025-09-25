package Vista

import Contrato.RectanguloContrato

class RectanguloView: RectanguloContrato.RectanguloView {

    private lateinit var presenter: RectanguloContrato.RectanguloPresentador

    fun setPresenter(presentador: RectanguloContrato.RectanguloPresentador){
        presenter=presentador;
    }
    fun inicio(){
        println("---Calculadora de rectangulos----")
        println("Captura la base: ")
        val b = readln().toFloat()
        println("Captura la altura: ")
        val h = readln().toFloat()


        println("Menu de opciones")
        println("[1]-Calcular area...")
        println("[2]-Calcular perimetro...")
        println("[3]-Calcular tipo de figura...")
        println("[4]-Salir...")
        val op: String=readln().toString()

        when(op){
            "1" -> presenter.CalcularArea(base=b, altura=h)
            "2" -> presenter.CalcularPerimetro(base=b, altura=h)
            "3" -> presenter.CalcularTipoFigura(base=b, altura=h)
            "4" -> return
        }
    }
    override fun ShowArea(area: Float) {
        println("El area del rectangulo  es: ${area} m2")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El perimetro total del rectangulo es: ${perimetro} m")
    }

    override fun ShowTipoFigura(tipo: String) {
        println("Con los datos dados esta figura es un:${tipo}")
    }

    override fun ShowError() {
        println("Los datos dados no forman un rectangulo")
    }
}