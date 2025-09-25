import Presentador.RectanguloPresenter
import Vista.RectanguloView

fun main (){
    var objeto = RectanguloView()
    var presentador = RectanguloPresenter(objeto)
    objeto.setPresenter(presentador)
    println("Punto de entrada..")
    objeto.inicio()
}