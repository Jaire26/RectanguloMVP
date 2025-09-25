package Contrato

interface RectanguloContrato {

    interface RectanguloView{
        fun ShowArea(area: Float)
        fun ShowPerimetro(perimetro:Float)
        fun ShowTipoFigura(tipo: String)
        fun ShowError();
    }

    interface RectanguloModel{
        fun CalcularArea(base:Float, altura:Float):Float
        fun CalcularPerimetro(base:Float, altura:Float):Float;
        fun ValidarTipoFigura(base:Float, altura:Float): String

        fun ValidarRectangulo(base:Float, altura:Float): Boolean
    }


    interface RectanguloPresentador {
        fun CalcularArea(base:Float, altura:Float)
        fun CalcularPerimetro(base:Float, altura:Float)
        fun CalcularTipoFigura(base:Float, altura:Float)
    }
}