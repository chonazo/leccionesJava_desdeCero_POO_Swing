package perimetroyareaheron;

public class Area {

    public float CalcularAreaCuadrado(float lado) {
        //El area de un cuadra es A=l*l 
        float area = lado * lado;

        return area;

    }

    public float CalcularAreaCirculo(float radio) {
        //El area de un circulo es A= pi*(2r)
        float area = (float) (Math.PI * Math.pow(radio, 2));

        return area;
    }

    public float CalcularAreaTriangulo(float base, float altura) {
        //el arera de un triangulo es A=b*h/2
        float area = (base * altura) / 2;

        return area;
    }

    public float CalcularAreaRectangulo(float altura, float base) {
        //el area de un rectangulo es igual a A=h*b
        float area = altura * base;

        return area;

    }
}
