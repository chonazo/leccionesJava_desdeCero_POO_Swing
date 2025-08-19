package SumaNumerosAnteriores;

public class EjecutarSuma {

    public static void main(String[] args) {

        SumaAnterioresRecursivo suma = new SumaAnterioresRecursivo();

        int resultado = suma.Suma(5);

        System.out.println("la suma se los numeros anteriores es: " + resultado);
    }

}
