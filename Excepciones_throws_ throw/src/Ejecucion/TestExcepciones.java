package Ejecucion;

import Aritmetica.Division;
import java.io.File;

public class TestExcepciones {

    public static void main(String[] args) {
        int resultado = 0;

        try {
            resultado = Division.dividir(10, 0);

        } catch (Exception exception) {
            exception.printStackTrace(System.out);
        } finally {
            System.out.println("**** FIN DEL PROGRAMA ****");
        }
        System.out.println("Resultado: " + resultado);
        
    }
}
