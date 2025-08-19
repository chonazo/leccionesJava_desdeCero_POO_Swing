package ecuacion;

public class Raices {

    private double a;
    private double b;
    private double c;

    public Raices(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    //metodo obtiene la raiz cuadrada de la la ecuacion
    private double obtenerDiscriminate() {
        return Math.sqrt(Math.pow(b, 2) - 4 * a * c);

    }

    //metodo que nos da las dos soluciones de la ecuacion
    private void obtenerRaices() {
        double X1 = -b + obtenerDiscriminate() / 2 * a;
        double X2 = -b - obtenerDiscriminate() / 2 * a;
        System.out.println("La solicion (X1) es: " + X1);
        System.out.println("La solucion (X2) es: " + X2);
    }

    //metodo que en caso que la raiz de la ecuacion de valor cero nos calcule una unica solucion
    private void obtenerRaiz() {
        double solucion = -b / 2 * a;
        System.out.println("La unica solucion es: " + solucion);
    }

    //si la raiz cuadrada tiene valor (no es cero) me va retornar un true 
    //en este caso la ecuacion de segundo grado nos dara dos resultados X1 y X2.
    private boolean comprobarSiTieneRaices() {
        return obtenerDiscriminate() > 0;

    }

    //si la raiz cuadrada de la ecuacion tiene valor cero va retornarnos true
    //en este caso la ecuacion tendria un unico resultado -b/2*a.
    private boolean comprobarSiTieneRaiz() {
        return obtenerDiscriminate() == 0;
    }

    public void calcular() {

        //si comprobarSiTieneRaices() me da true, entonces me dara dos resultados llama al metodo obtenerRaices()
        if (comprobarSiTieneRaices()) {
            obtenerRaices();

        } //caso contrario si comprobarSiTieneRaiz() me da true, entonces me dara un resultado y llama al metodo obtenerRaiz()
        else if (comprobarSiTieneRaiz()) {
            obtenerRaiz();

        } //si nunguno de estas condiciones se cumple no tiene un resultado la ecuacion
        else {
            System.out.println("Resultado invalido");
        }

    }
}
