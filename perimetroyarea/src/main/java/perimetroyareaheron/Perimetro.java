package perimetroyareaheron;

public class Perimetro {

    public float CalcularPerimetroCuadrado(float lado) {
        // El perimetro de un cuadrado es lado*4
        float perimetro = lado * 4;

        return perimetro;
    }

    public float CalcularPerimetroCirculo(float diametro) {
        //El perimetro de un circulo es P=pi*diametro
        float perimetro = (float) (diametro * Math.PI);

        return perimetro;
    }

    public float CalcularPerimetroTriangulo(float lado1, float lado2, float lado3) {
        //El perimetro de un triangulo es (P = lado a + lado b + lado c) la suma de sus lados 
        float perimetro = lado1 + lado2 + lado3;

        return perimetro;

    }

    public float CalcularPerimetroRectangulo(float base, float altura) {
        //El perimetro de un rectungo es P = 2.b + 2.h

        float perimetro = (float) (Math.pow(base, 2) + Math.pow(altura, 2));

        return perimetro;
    }

}
