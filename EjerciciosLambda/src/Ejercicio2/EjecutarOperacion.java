package Ejercicio2;

public class EjecutarOperacion {

    public void calcular() {
        /* Forma imperativa con clases anonimas  
        Operacion operacion = new Operacion() {
            @Override
            public double calcularPromedio(double n1, double n2) {
                return (n1 + n2) / 2;
            }
        };

        System.out.println("El resultado es: " + operacion.calcularPromedio(2, 3));*/
        Operacion operacion = (x, y) -> (x + y) / 2;
        System.out.println("El resultado es: "+operacion.calcularPromedio(2, 3));
    }
    

    public static void main(String[] args) {
        EjecutarOperacion eje = new EjecutarOperacion();
        eje.calcular();
    }

}
